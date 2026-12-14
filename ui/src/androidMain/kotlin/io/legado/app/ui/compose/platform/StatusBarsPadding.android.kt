package io.legado.app.ui.compose.platform

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// 状态栏/导航栏应有高度进程级缓存: 采样走 getInsetsIgnoringVisibility —— 隐藏/显隐动画
// 期间也能取到真实高度, 消除"冷启动直达沉浸式页 → 缓存为 0"与"沉浸式内旋转 → 缓存陈旧"
// 两个问题; 仅在配置变化 (横竖屏/多窗口等) 时经组合重采, 不订阅 insets 流 (非逐帧)。
private var cachedVisibleStatusBarHeightPx = 0
private var cachedVisibleNavigationBarHeightPx = 0

/**
 * 系统 `status_bar_height` 资源兜底值。
 *
 * 冷启动第一帧 [ViewCompat.getRootWindowInsets] 可能返回 null (insets 尚未派发),
 * 无动画的窗口 (墨水屏专版关掉了所有窗口动画) 首帧即成为稳态画面, 于是顶部会永久
 * 停在"0 避让"上 —— 表现为顶栏与系统状态栏重叠且点击落到系统栏。系统维度值在
 * insets 到达前就能给出正确高度, 用它播种 + 后续帧重采即可消除该竞态。
 */
private fun Context.systemStatusBarHeightPx(): Int = runCatching {
    val id = resources.getIdentifier("status_bar_height", "dimen", "android")
    if (id > 0) resources.getDimensionPixelSize(id) else 0
}.getOrDefault(0)

private fun ViewCompatSampleStatusBar(view: android.view.View): Int =
    ViewCompat.getRootWindowInsets(view)
        ?.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.statusBars())?.top ?: 0

private fun ViewCompatSampleNavigationBar(view: android.view.View): Int =
    ViewCompat.getRootWindowInsets(view)
        ?.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.navigationBars())?.bottom ?: 0

/**
 * 状态栏应有高度 px: 走 getInsetsIgnoringVisibility 采样真实状态栏高度
 * (隐藏/显隐动画期间同样有效), 配置变化时重采。
 *
 * 采样失败 (返回 0/null) 时先用系统维度兜底, 并在后续若干帧里继续重采,
 * 拿到真实 insets 后写入缓存, 避免首帧竞态把 0 固化成稳态。
 */
@Composable
actual fun rememberVisibleStatusBarHeightPx(): Int {
    val view = LocalView.current
    val context = LocalContext.current
    val config = LocalConfiguration.current
    var height by remember(config) {
        val sampled = ViewCompatSampleStatusBar(view)
        val initial = when {
            sampled > 0 -> sampled
            cachedVisibleStatusBarHeightPx > 0 -> cachedVisibleStatusBarHeightPx
            else -> context.systemStatusBarHeightPx()
        }
        if (initial > 0) cachedVisibleStatusBarHeightPx = initial
        mutableIntStateOf(initial)
    }
    // 首帧 root insets 尚未派发时: 最多重试 20 帧, 拿到真实值就停; 期间用兜底值显示,
    // 不产生可见跳动, 也不订阅逐帧 insets 流。
    if (height <= 0) {
        LaunchedEffect(view, config) {
            var tries = 0
            while (tries < 20) {
                val sampled = ViewCompatSampleStatusBar(view)
                if (sampled > 0) {
                    cachedVisibleStatusBarHeightPx = sampled
                    height = sampled
                    return@LaunchedEffect
                }
                tries++
                withFrameNanosCompat()
            }
            val fallback = context.systemStatusBarHeightPx()
            if (fallback > 0) {
                cachedVisibleStatusBarHeightPx = fallback
                height = fallback
            }
        }
    }
    return height
}

/**
 * 导航栏应有高度 px: 同 [rememberVisibleStatusBarHeightPx] 语义 (bottom)。
 */
@Composable
actual fun rememberVisibleNavigationBarHeightPx(): Int {
    val view = LocalView.current
    val config = LocalConfiguration.current
    var height by remember(config) {
        val sampled = ViewCompatSampleNavigationBar(view)
        val initial = if (sampled > 0) sampled else cachedVisibleNavigationBarHeightPx
        if (initial > 0) cachedVisibleNavigationBarHeightPx = initial
        mutableIntStateOf(initial)
    }
    if (height <= 0) {
        LaunchedEffect(view, config) {
            var tries = 0
            while (tries < 20) {
                val sampled = ViewCompatSampleNavigationBar(view)
                if (sampled > 0) {
                    cachedVisibleNavigationBarHeightPx = sampled
                    height = sampled
                    return@LaunchedEffect
                }
                tries++
                withFrameNanosCompat()
            }
        }
    }
    return height
}

/** 等一帧: 抽出来避免在两个 actual 里各写一份 withFrameNanos 泛型调用。 */
private suspend fun withFrameNanosCompat() {
    androidx.compose.runtime.withFrameNanos { }
}

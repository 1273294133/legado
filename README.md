# [English](English.md) [中文](README.md)

[![icon_android](https://github.com/gedoor/gedoor.github.io/blob/master/static/img/legado/icon_android.png)](https://play.google.com/store/apps/details?id=io.legado.play.release)
<a href="https://jb.gg/OpenSourceSupport" target="_blank">
<img width="24" height="24" src="https://resources.jetbrains.com/storage/products/company/brand/logos/jb_beam.svg?_gl=1*135yekd*_ga*OTY4Mjg4NDYzLjE2Mzk0NTE3MzQ.*_ga_9J976DJZ68*MTY2OTE2MzM5Ny4xMy4wLjE2NjkxNjMzOTcuNjAuMC4w&_ga=2.257292110.451256242.1669085120-968288463.1639451734" alt="idea"/>
</a>

<div align="center">
<img width="125" height="125" src="https://github.com/1273294133/legado/raw/master/app/src/main/res/mipmap-xxxhdpi/ic_launcher.png" alt="legado"/>  
  
Legado / 开源阅读
<br>
Legado 是一款基于 Kotlin Multiplatform 构建的自由开源阅读应用，支持 Android、桌面端（Windows / macOS /
Linux）、iOS 和鸿蒙。
</div>

[![](https://img.shields.io/github/v/release/1273294133/legado?label=Release&color=blue)](https://github.com/1273294133/legado/releases/latest) [![](https://img.shields.io/badge/-Contents:-696969.svg)](#contents) [![](https://img.shields.io/badge/-About-F5F5F5.svg)](#About-关于本仓库-) [![](https://img.shields.io/badge/-Platform-F5F5F5.svg)](#Platform-支持平台-) [![](https://img.shields.io/badge/-Function-F5F5F5.svg)](#Function-主要功能-) [![](https://img.shields.io/badge/-Download-F5F5F5.svg)](#Download-下载-) [![](https://img.shields.io/badge/-Community-F5F5F5.svg)](#Community-交流社区-) [![](https://img.shields.io/badge/-API-F5F5F5.svg)](#API-) [![](https://img.shields.io/badge/-Other-F5F5F5.svg)](#Other-其他-) [![](https://img.shields.io/badge/-Grateful-F5F5F5.svg)](#Grateful-感谢-) [![](https://img.shields.io/badge/-Interface-F5F5F5.svg)](#Interface-界面-)

>新用户？
>
>软件不提供内容，需要您自己手动添加，例如导入书源等。
>看看 [官方帮助文档](https://www.yuque.com/legado/wiki)，也许里面就有你要的答案。

# About-关于本仓库 [![](https://img.shields.io/badge/-About-F5F5F5.svg)](#About-关于本仓库-)

本仓库是 [huajideshutiao/legado](https://github.com/huajideshutiao/legado)（Legado 的 Kotlin Multiplatform 重构版）的个人
fork，随上游同步更新，主要用于自用构建、联调与功能试验。原版为 [gedoor/legado](https://github.com/gedoor/legado)。

| 项目     | 地址                                                                                  |
|--------|-------------------------------------------------------------------------------------|
| 本仓库    | https://github.com/1273294133/legado                                                |
| 上游重构版  | https://github.com/huajideshutiao/legado                                            |
| 原版（Java） | https://github.com/gedoor/legado                                                    |
| 构建流水线  | [Actions](https://github.com/1273294133/legado/actions)：`Test Build`（Android + 桌面三端）、`Build E-Ink`（墨水屏专版） |
| 已发布产物  | [Releases](https://github.com/1273294133/legado/releases) — 每个版本挂全部安装包与 `SHA256SUMS.txt` |

本 fork 相对原版的重点能力：

* **多端同源**：Android、桌面端（Windows / macOS / Linux）、iOS、鸿蒙共用同一套 KMP 代码。
* **TVBox 兼容层**：支持 spider jar、JS（drpy）等接口与 WebView 嗅探解析，接口格式沿用 FongMi / CatVod 生态。
* **可选脚本运行时**：Python / Node.js 兼容包按需下载，安装前校验 GitHub 发布页的 SHA-256 摘要，校验失败即中止。
* **墨水屏专版**：独立 flavor `eink`，单独包名与黑白图标，启动即锁定 E-Ink 模式（详见下方章节）。
* **隐私与安全**：不含统计埋点、设备指纹或第三方上报；网络请求只发生在你自行配置的书源、订阅源与 TVBox 接口之间。
  动态代码（书源 JS、spider jar、兼容包）本身具备执行能力，请只导入可信来源。

> 本仓库不发布正式发行版，构建产物请从 Actions 的 Artifacts 中获取；稳定版本请使用上游 Releases。

# Platform-支持平台 [![](https://img.shields.io/badge/-Platform-F5F5F5.svg)](#Platform-支持平台-)

Legado 已基于 Kotlin Multiplatform (KMP) 重构，同一套代码覆盖以下平台：

| 平台                           | 状态                                   |
|------------------------------|--------------------------------------|
| Android                      | ✅ 主力平台，功能完整                          |
| 桌面端（Windows / macOS / Linux） | ✅ Compose Multiplatform 桌面版          |
| iOS                          | 🟡 基本可用（iosApp）                      |
| 鸿蒙（HarmonyOS / OpenHarmony）  | 🚧 理论可用，构建时需开启 `enableOhosTarget` 开关 |

> 注：iOS 与鸿蒙暂只提供未签名包；功能完善度以 Android 版为准。

<a href="#readme">
    <img src="https://img.shields.io/badge/-返回顶部-orange.svg" alt="#" align="right">
</a>

# Function-主要功能 [![](https://img.shields.io/badge/-Function-F5F5F5.svg)](#Function-主要功能-)

1.自定义书源，自己设置规则，抓取网页数据，规则简单易懂，软件内有规则说明。<br>
2.列表书架，网格书架自由切换。<br>
3.书源规则支持搜索及发现，所有找书看书功能全部自定义，找书更方便。<br>
4.订阅内容,可以订阅想看的任何内容,看你想看<br>
5.支持替换净化，去除广告替换内容很方便。<br>
6.支持本地TXT、EPUB阅读，手动浏览，智能扫描。<br>
7.支持高度自定义阅读界面，切换字体、颜色、背景、行距、段距、加粗、简繁转换等。<br>
8.支持多种翻页模式，覆盖、仿真、滑动、滚动等。<br>
9.软件开源，持续优化，无广告。

<a href="#readme">
    <img src="https://img.shields.io/badge/-返回顶部-orange.svg" alt="#" align="right">
</a>

# Download-下载 [![](https://img.shields.io/badge/-Download-F5F5F5.svg)](#Download-下载-)

#### 本仓库构建件（推荐）

* [最新 Release](https://github.com/1273294133/legado/releases/latest) —— Android APK、墨水屏专版 APK、桌面三端安装包一次给齐，附 `SHA256SUMS.txt`
* [Actions](https://github.com/1273294133/legado/actions) —— 每次构建的临时产物（Artifacts）

| 产物                                       | 适用场景                                        |
|------------------------------------------|---------------------------------------------|
| `legado-android-arm64`                   | 绝大多数手机/平板（64 位，推荐）                          |
| `legado-android-armv7`                   | 老设备（32 位 ARM）                               |
| `legado-android-universal`               | 不确定架构时的通用包                                  |
| `legado-eink-arm64` / `-armv7` / `-universal` | 墨水屏专版，可与上面的常规包同时安装                          |
| `legado-*-coexist`                       | 需要和上游原版共存安装时使用（包名带 `.releaseA`）              |
| `legado-desktop-*`                       | Windows MSI/便携包、macOS DMG、Linux DEB/RPM     |

> 全部产物为 **debug 签名**，适合侧载；需要正式签名请配置 4 个 `RELEASE_*` secrets 后触发 `Test Build`。

#### 上游稳定版

* [huajideshutiao/legado Releases](https://github.com/huajideshutiao/legado/releases/latest)

#### 墨水屏（E-Ink）专版

| 项目     | 说明                                                                 |
|--------|--------------------------------------------------------------------|
| 包名     | `shutiao.reader.eink.release`，可与常规包同时安装，互不覆盖                          |
| 名称     | 阅读·墨水屏                                                             |
| 图标     | 纯黑白描边图标（白色底 + 黑色设备轮廓与文本行），无渐变、无阴影，黑白屏上无抖动                            |
| 界面     | 启动即锁定 E-Ink 模式：白底黑字、黑色强调色、去掉封面模糊/呼吸光效/渐变滚动/转场动画，窗口转场也置空               |
| 下载     | [Releases · eink](https://github.com/1273294133/legado/releases/tag/eink) —— 每次构建自动更新，保留最近两个版本 |
| 构建     | Actions → `Build E-Ink`，或本地 `./gradlew assembleEinkRelease`         |
| 签名     | 未注入正式密钥时自动回落 debug 签名，侧载可用                                           |

> 专版不会改动你已有的主题偏好在常规包里的值：E-Ink 在读取层强制生效，切回常规包仍是原来的主题设置。

<a href="#readme">
    <img src="https://img.shields.io/badge/-返回顶部-orange.svg" alt="#" align="right">
</a>

#### iOS / 鸿蒙（HarmonyOS）

* 未签名 IPA 与未签名 HAP - [多平台测试版](https://github.com/huajideshutiao/legado/releases/tag/multiplatform-test)（iOS 可用
  SideStore / AltStore 自签侧载）

<a href="#readme">
    <img src="https://img.shields.io/badge/-返回顶部-orange.svg" alt="#" align="right">
</a>

# Community-交流社区 [![](https://img.shields.io/badge/-Community-F5F5F5.svg)](#Community-交流社区-)

#### Telegram

[![Telegram-group](https://img.shields.io/badge/Telegram-%E7%BE%A4%E7%BB%84-blue)](https://t.me/+mT22ceIeiSllM2U1)

<a href="#readme">
    <img src="https://img.shields.io/badge/-返回顶部-orange.svg" alt="#" align="right">
</a>

# API [![](https://img.shields.io/badge/-API-F5F5F5.svg)](#API-)
* 阅读3.0 提供 `Web方式` 的API。您可以在[这里](api.md)根据需要自行调用。 
* 可通过url唤起阅读进行一键导入,url格式: legado://import/{path}?src={url}
* path类型: bookSource,rssSource,replaceRule,textTocRule,httpTTS,theme,readConfig,dictRule,[addToBookshelf](/app/src/main/java/io/legado/app/ui/association/AddToBookshelfDialog.kt),read
* path类型解释: 书源,订阅源,替换规则,本地txt小说目录规则,在线朗读引擎,主题,阅读排版,添加到书架,直接阅读(已在书架则直接阅读,否则抓取详情后进入详情页)
* 也可通过url直接打开书籍阅读: url格式: legado://import/read?src={url} (已在书架直接阅读,
  否则进详情页)

<a href="#readme">
    <img src="https://img.shields.io/badge/-返回顶部-orange.svg" alt="#" align="right">
</a>

# Other-其他 [![](https://img.shields.io/badge/-Other-F5F5F5.svg)](#Other-其他-)
##### 免责声明
https://gedoor.github.io/Disclaimer

##### 阅读3.0
* [书源规则](https://mgz0227.github.io/The-tutorial-of-Legado/)
* [帮助文档](/ui/src/commonMain/composeResources/files/web/help/md/appHelp.md)
* [web端书架](https://github.com/gedoor/legado_web_bookshelf)
* [web端源编辑](https://github.com/gedoor/legado_web_source_editor)

<a href="#readme">
    <img src="https://img.shields.io/badge/-返回顶部-orange.svg" alt="#" align="right">
</a>

# Grateful-感谢 [![](https://img.shields.io/badge/-Grateful-F5F5F5.svg)](#Grateful-感谢-)
> * org.jsoup:jsoup - HTML解析器
> * com.fleeksoft.ksoup:ksoup - KMP版HTML解析器（用于XPath）
> * jershell/rjpath - KMP JSONPath实现（替代jayway）
> * com.github.gedoor:rhino-android - JavaScript引擎
> * com.squareup.okhttp3:okhttp - HTTP客户端
> * com.github.bumptech.glide:glide - 图片加载
> * org.nanohttpd:nanohttpd - 内置HTTP服务器
> * org.nanohttpd:nanohttpd-websocket - WebSocket支持
> * cn.bingoogolapple:bga-qrcode-zxing - 二维码扫描
> * com.jaredrummler:colorpicker - 颜色选择器
> * io.noties.markwon:core - Markdown渲染
> * io.noties.markwon:image-glide - Markdown图片加载
> * com.hankcs:hanlp - 中文分词
> * com.positiondev.epublib:epublib-core - EPUB解析
<a href="#readme">
    <img src="https://img.shields.io/badge/-返回顶部-orange.svg" alt="#" align="right">
</a>

# Interface-界面 [![](https://img.shields.io/badge/-Interface-F5F5F5.svg)](#Interface-界面-)
<img src="https://github.com/gedoor/gedoor.github.io/blob/master/static/img/legado/%E9%98%85%E8%AF%BB%E7%AE%80%E4%BB%8B1.jpg" width="270"><img src="https://github.com/gedoor/gedoor.github.io/blob/master/static/img/legado/%E9%98%85%E8%AF%BB%E7%AE%80%E4%BB%8B2.jpg" width="270"><img src="https://github.com/gedoor/gedoor.github.io/blob/master/static/img/legado/%E9%98%85%E8%AF%BB%E7%AE%80%E4%BB%8B3.jpg" width="270">
<img src="https://github.com/gedoor/gedoor.github.io/blob/master/static/img/legado/%E9%98%85%E8%AF%BB%E7%AE%80%E4%BB%8B4.jpg" width="270"><img src="https://github.com/gedoor/gedoor.github.io/blob/master/static/img/legado/%E9%98%85%E8%AF%BB%E7%AE%80%E4%BB%8B5.jpg" width="270"><img src="https://github.com/gedoor/gedoor.github.io/blob/master/static/img/legado/%E9%98%85%E8%AF%BB%E7%AE%80%E4%BB%8B6.jpg" width="270">

<a href="#readme">
    <img src="https://img.shields.io/badge/-返回顶部-orange.svg" alt="#" align="right">
</a>

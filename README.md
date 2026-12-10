# HyperTransitIsland

K100PM / HyperOS 4 / Android 17 目标设备的公交导航超级岛 LSPosed 模块工程。

## 当前版本：0.2.0-dev

### 已包含
- Android 应用工程和 LSPosed legacy 模块元数据。
- `xposed_init` 入口及高德进程识别。
- 高德 Activity 生命周期诊断日志。
- 简体中文状态页。
- GitHub Actions 自动构建 Debug APK。
- 不猜测高德私有 API，不注入虚构站点或倒计时。

### 尚未完成（请勿误认为已实现）
- 读取高德实时公交导航状态。
- 当前站 / 下一站 / 剩余站数 / ETA。
- ColorOS 流体云样式 SystemUI 浮岛。
- 通知栏和锁屏实时卡片。
- K100PM + HyperOS 4 + Android 17 实机兼容性验证。

这些部分依赖目标版本高德的实际运行时类结构，以及 HyperOS SystemUI 对动态显示的限制。需要先在目标手机开启模块、运行公交导航并收集日志，才能安全编写对应版本适配器。

## 构建方式（GitHub）
1. 在 GitHub 新建一个空仓库。
2. 解压本项目 ZIP，将里面 `HyperTransitIsland` 文件夹的**全部内容**上传到仓库根目录（确保根目录直接看到 `settings.gradle`、`app/`、`.github/`）。
3. 推送到 `main` 或 `master`，或在 Actions 页面手动运行 `Build HyperTransitIsland APK`。
4. 打开成功的工作流，进入 Artifacts，下载 `HyperTransitIsland-debug-apk`。
5. 解压 Artifact，得到 Debug APK。

## 手机启用步骤
1. 安装 APK。
2. 打开 LSPosed → 模块，启用 HyperTransitIsland。
3. 作用域仅选择高德地图（包名 `com.autonavi.minimap`）。
4. 强制停止并重新打开高德地图。
5. 进入公交导航，复现一次导航流程。
6. 用 LSPosed 日志或 `adb logcat -s HyperTransitIsland` 查看诊断信息。

## 版本/构建约束
- JDK 17
- Gradle 8.13
- Android SDK Platform 36
- Android Gradle Plugin 8.13.2
- Xposed API 82（compileOnly）

Android 17 的 API 级别/构建平台支持需要以目标环境实际安装的 Android SDK 为准。本项目目前 compileSdk 36、targetSdk 35；它是 Android 17 目标机上的开发构建，不等于已经完成 API 37 专项适配。

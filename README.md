# 离域守护 - 安卓原生 App

面向老人监护人的安全监控应用，配套智能手环 LY-01，实现"老人零操作，全自动守护"。

## 技术栈

- **语言**：Kotlin
- **UI**：Jetpack Compose + Material 3（Material You 设计系统）
- **架构**：单 Activity + Navigation Compose + ViewModel（MAD 现代安卓开发）
- **依赖管理**：Version Catalog（`gradle/libs.versions.toml`）
- **最低 SDK**：26（Android 8.0）
- **目标 SDK**：34（Android 14）

## 功能概览（MVP 核心层）

| 模块 | 功能 |
|------|------|
| 守护首页 | 实时位置地图示意、安全区域状态徽章、设备状态卡、预警记录、模拟预警交互、一键导航 |
| 消息中心 | 预警历史列表，按时间倒序，高危/提醒/信息分级展示 |
| 健康监测 | 心率、步数、血氧、血压概览，近7天趋势图 |
| 我的 | 监护人信息、老人档案、设备信息、账户/家庭/设备/通知/隐私设置入口 |

## 项目结构

```
liyu-guardian-app/
├── settings.gradle.kts
├── build.gradle.kts
├── gradle.properties
├── gradle/libs.versions.toml          # Version Catalog
└── app/
    ├── build.gradle.kts
    ├── proguard-rules.pro
    └── src/main/
        ├── AndroidManifest.xml
        ├── res/                        # 资源（图标、字符串、主题、颜色）
        └── java/com/liyu/guardian/
            ├── GuardianApplication.kt
            ├── MainActivity.kt
            ├── service/LocationService.kt   # 定位服务占位（后续接入真实定位）
            ├── ui/
            │   ├── theme/               # Color / Type / Theme / Shape
            │   ├── navigation/          # GuardianNavHost + GuardianDestination
            │   ├── components/          # StatusBadge / DeviceStatusCard / AlertItem / MapPlaceholder
            │   └── screens/             # home / health / messages / profile
            ├── data/
            │   ├── model/               # 数据模型
            │   └── mock/                # 模拟数据
            └── util/                    # 工具扩展
```

## 如何构建

### 环境要求

- Android Studio Koala（2024.1.1）或更高版本
- JDK 17
- Android SDK 34
- Kotlin 2.0+

### 步骤

1. 打开 Android Studio，选择 `Open`，定位到 `liyu-guardian-app` 目录。
2. 等待 Gradle Sync 完成（首次会下载依赖）。
3. 连接 Android 设备或启动模拟器（API 26+）。
4. 点击 `Run` 按钮运行应用。

### 命令行构建

```bash
# 生成 Gradle Wrapper（如未包含）
gradle wrapper --gradle-version 8.9

# Debug 构建
./gradlew assembleDebug

# 安装到已连接设备
./gradlew installDebug
```

## 交互说明

守护首页的"模拟预警"按钮可演示完整预警流程：

1. 点击"模拟预警"按钮
2. 安全区域变红、定位点移出安全区
3. 状态徽章从绿色"安全区内"变为红色"已超出安全区域"
4. 设备卡片背景变红
5. 新增一条高危预警记录
6. 弹出安全预警对话框
7. 底部 Snackbar 提示"已发送提醒给家属"
8. 按钮变为绿色"恢复安全状态"，点击可恢复

## 后续迭代

- **进阶层**：真实定位 SDK 接入、跌倒检测、多监护人协同、亲情通话、老人端极简 App
- **创新层**：AI 异常行为识别、走失协同寻人、室内定位融合、社区守护网络

## 许可

离域守护团队 · 初赛作品

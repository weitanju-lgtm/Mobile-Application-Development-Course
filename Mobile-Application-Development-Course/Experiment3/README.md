# Experiment3 - Activity 生命周期与 Service 实验

## 项目简介

Android 移动应用开发课程实验三，主要学习 Android 中的 Activity 生命周期管理和 Service 组件通信。

## 功能

- **Activity 间通信**: 从 ActivityA 输入消息，传递到 ActivityB 显示
- **Service 绑定**: 通过 Binder 模式绑定本地 Service
- **Service 消息传递**: 向 Service 发送消息并获取响应
- **生命周期回调**: 在 Activity/Service 的各生命周期方法中输出 Toast 提示

## 技术栈

| 技术 | 说明 |
|------|------|
| 语言 | Kotlin |
| UI 框架 | XML (LinearLayout) |
| 构建工具 | Gradle (Kotlin DSL) |
| 组件 | Activity, Service, Binder |

## 项目结构

```
Experiment3/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/experiment3/
│   │   │   ├── MainActivity.kt        # ActivityA - 主界面
│   │   │   ├── ActivityB.kt           # ActivityB - 接收消息
│   │   │   ├── MyService.kt           # 本地 Service
│   │   │   └── ui/theme/              # 主题配置
│   │   ├── res/layout/
│   │   │   ├── activity_a.xml         # ActivityA 布局
│   │   │   └── activity_b.xml         # ActivityB 布局
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
└── gradlew
```

## 界面说明

### ActivityA
- 文本输入框：输入要发送的消息
- 启动 ActivityB 并传值：携带消息跳转到 ActivityB
- 绑定 Service：绑定本地 Service
- 解绑 Service：解除 Service 绑定
- 发送消息到 Service：将输入的消息发送给 Service
- 从 Service 获取消息：从 Service 读取当前消息

### ActivityB
- 显示从 ActivityA 接收到的消息
- 返回按钮：返回 ActivityA

## 运行方式

1. 使用 Android Studio 打开 `Experiment3/` 目录
2. 等待 Gradle 同步完成
3. 连接设备或启动模拟器
4. 点击运行按钮
# Hello - Android 入门实验

## 项目简介

Android 移动应用开发课程的入门实验，使用 Kotlin + Jetpack Compose 构建的第一个 Android 应用。

## 功能

- 显示 "Hello Android!" 问候语
- 使用 Material 3 设计风格
- 支持 Edge-to-Edge 显示模式

## 技术栈

| 技术 | 说明 |
|------|------|
| 语言 | Kotlin |
| UI 框架 | Jetpack Compose + Material 3 |
| 构建工具 | Gradle (Kotlin DSL) |
| 最低 SDK | 由 build.gradle.kts 定义 |

## 项目结构

```
Hello/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/hello/
│   │   │   ├── MainActivity.kt        # 主 Activity
│   │   │   └── ui/theme/              # 主题配置
│   │   ├── res/                       # 资源文件
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts                   # 项目级构建配置
├── settings.gradle.kts
└── gradlew                            # Gradle Wrapper
```

## 运行方式

1. 使用 Android Studio 打开 `Hello/` 目录
2. 等待 Gradle 同步完成
3. 连接设备或启动模拟器
4. 点击运行按钮
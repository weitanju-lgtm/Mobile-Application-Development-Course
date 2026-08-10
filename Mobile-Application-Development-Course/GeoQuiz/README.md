# GeoQuiz - 地理问答实验

## 项目简介

Android 移动应用开发课程实验二，一个地理知识问答应用。本项目目前为骨架项目，后续将实现地理问答的核心功能。

## 计划功能

- 显示地理知识选择题
- 判断答案对错并给出反馈
- 计分功能
- 多题轮换

## 技术栈

| 技术 | 说明 |
|------|------|
| 语言 | Kotlin |
| UI 框架 | Jetpack Compose + Material 3 |
| 构建工具 | Gradle (Kotlin DSL) |

## 项目结构

```
GeoQuiz/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/geoquiz/
│   │   │   ├── MainActivity.kt        # 主 Activity
│   │   │   └── ui/theme/              # 主题配置
│   │   ├── res/                       # 资源文件
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
└── gradlew
```

## 运行方式

1. 使用 Android Studio 打开 `GeoQuiz/` 目录
2. 等待 Gradle 同步完成
3. 连接设备或启动模拟器
4. 点击运行按钮

> **注意**: 当前项目仅包含默认模板代码，GeoQuiz 的核心功能尚未实现，后续将在此基础之上完成开发。
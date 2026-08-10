# Experiment4 - 数据存储与音乐播放器实验

## 项目简介

Android 移动应用开发课程实验四，综合学习 Android 数据持久化机制和多媒体播放功能。

## 功能

### 登录页面
- 用户名和密码输入
- 使用 SharedPreferences 持久化存储登录信息
- 下次打开应用时自动填充

### 音乐播放器
- 选择本地音乐文件
- 播放 / 暂停 / 停止控制
- 实时播放进度显示
- 音频焦点管理（来电等中断时自动暂停）
- 多种音频格式支持（MP3、FLAC、WAV、OGG、AAC）

### 数据持久化
- **SharedPreferences**: 存储登录凭据
- **SQLite 数据库**: 存储音乐播放状态，支持版本升级
- 播放状态恢复：重新打开应用时恢复上次播放的音乐和进度

## 技术栈

| 技术 | 说明 |
|------|------|
| 语言 | Kotlin |
| UI 框架 | Jetpack Compose + Material 3 |
| 数据存储 | SharedPreferences, SQLite (SQLiteOpenHelper) |
| 音频播放 | MediaPlayer + AudioFocus |
| 构建工具 | Gradle (Kotlin DSL) |

## 项目结构

```
Experiment4/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/experiment4/
│   │   │   ├── MainActivity.kt           # 登录页面
│   │   │   ├── MusicPlayerActivity.kt    # 音乐播放器
│   │   │   ├── DatabaseHelper.kt         # SQLite 数据库操作
│   │   │   └── ui/theme/                 # 主题配置
│   │   ├── res/
│   │   │   ├── layout/activity_music_player.xml
│   │   │   └── values/
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
└── gradlew
```

## 数据表结构

### state 表

| 字段 | 类型 | 说明 |
|------|------|------|
| `_id` | INTEGER | 主键，自增 |
| `music_name` | TEXT | 音乐名称 |
| `progress` | INTEGER | 播放进度（毫秒） |
| `time` | TEXT | 保存时间 |
| `duration` | INTEGER | 音乐总时长 |
| `file_uri` | TEXT | 文件 URI 路径 |

## 运行方式

1. 使用 Android Studio 打开 `Experiment4/` 目录
2. 等待 Gradle 同步完成
3. 连接设备或启动模拟器
4. 点击运行按钮
5. 输入用户名密码登录（信息将自动保存）
6. 在音乐播放器页面点击"选择音乐"选取本地音频文件
# RectangleFillInterface - 矩形填图益智游戏

## 项目简介

一款基于 Jetpack Compose 构建的 Android 逻辑益智游戏。在 20×20 的网格中，玩家通过拖拽选中矩形区域来填充颜色，目标是让每个矩形的单元格数量恰好等于该区域内提示数字的值。

## 游戏规则

1. 网格中分布着带有数字和颜色的**提示单元格**
2. 拖拽（或点击）选中一个矩形区域
3. 所选区域**必须且只能包含一个**提示数字
4. 若矩形内的单元格数量等于提示数字，则矩形被成功填充为该数字的颜色
5. 若数字不匹配，弹出提示"矩形大小与提示数字不匹配"
6. 所选区域不能包含已被填充的单元格
7. 不能选择零个或多个提示数字的区域

## 操作方式

| 操作 | 说明 |
|------|------|
| **拖拽** | 在网格上拖拽绘制矩形选区，松手后自动判定 |
| **点击** | 点击提示数字所在的单元格，若该格数字为 1，则单个单元格被填充 |

## 技术栈

| 技术 | 说明 |
|------|------|
| 语言 | Kotlin |
| UI 框架 | Jetpack Compose + Material 3 |
| 手势检测 | `pointerInput` + `detectDragGestures` + `detectTapGestures` |
| 构建工具 | Gradle (Kotlin DSL) |

## 项目结构

```
RectangleFillInterface/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/rectanglefillinterface/
│   │   │   ├── MainActivity.kt          # 游戏主逻辑（含初始游戏数据）
│   │   │   └── ui/theme/                # 主题（Color/Theme/Type）
│   │   ├── res/
│   │   │   └── values/                  # 颜色、字符串、主题资源
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
└── gradlew
```

## 核心实现

### 数据模型

- `CellData`: 初始游戏数据（数字 + 颜色）
- `CellState`: 运行时单元格状态（含 filled/fillColor/selected 标记）
- `initialGameGrid`: 20×20 的预设谜题数据

### 拖拽选区

通过 `pointerInput` 监听拖拽手势，实时计算拖拽起点到当前点的矩形范围，高亮显示选中区域。

### 填充判定

`fillRectangle()` 函数检查：
- 选区是否包含已填充单元格
- 选区内的提示数字数量（必须恰好为 1）
- 提示数字是否等于矩形的单元格数量

## 运行方式

1. 使用 Android Studio 打开 `RectangleFillInterface/` 目录
2. 等待 Gradle 同步完成
3. 连接设备或启动模拟器
4. 点击运行按钮
5. 在网格上拖拽开始游戏
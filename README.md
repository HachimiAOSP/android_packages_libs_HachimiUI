# HachimiUI

HachimiAOSP 系统应用共用的 Compose 组件库。通过 Soong 静态链接，使用宿主的 Material 3 主题。

## 接入

将仓库放在 `packages/libs/HachimiUI`。在使用 Compose 的模块中加入依赖，保留原有的 Compose Runtime 配置。

```bp
static_libs: [
    "androidx.compose.runtime_runtime",
    "HachimiUI",
],
```

组件位于 `org.hachimi.ui`。数据、导航和设置读写由调用方管理。

| 组件 | 用途 |
|---|---|
| `AdaptiveSettingsPane` | 按可用宽度展示分类和详情。达到 720 dp 时并排显示，较窄时由 `showDetail` 控制当前页。 |
| `InfoCard` | 显示标题、数值和可选图标，可在数值下方插入内容。 |
| `SegmentedUsageBar` | 按列表顺序显示各项用量，剩余空间表示可用容量。总量和分项使用相同单位。 |

## Gallery

在完成 lunch 的源码树中运行 `uni HachimiUIGallery`。安装后打开 HachimiUI 组件库，按组件名或来源搜索。

- MD3E 和 Spa 分组直接展示 Google 组件。
- HachimiUI 分组展示本仓库维护的组合组件。
- 桌面设置和关于平板电脑使用模拟数据。切换分类、调整滑块和编辑设备名称只影响预览。

## 维护

先检查当前源码树中的 Material 3 Expressive 和 SettingsLib Spa。已有控件直接调用。跨页面复用的组合放入库，页面专用逻辑留在应用中。

代码采用 [Apache-2.0](LICENSE)。示例页布局参考 HachimiAOSP Launcher3 的 HomeSettingsScreen 和 Settings 的 AboutDeviceScreen。猫头图案沿用 HachimiAOSP Settings 中的 `hachimi_about_cat_logo.png`。

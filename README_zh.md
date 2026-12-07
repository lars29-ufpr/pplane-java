> **Language / Idioma:** [English](README.md) | [Português](README_pt_BR.md) | [Español](README_es.md) | [Français](README_fr.md) | [Русский](README_ru.md) | [Български](README_bg.md) | [Українська](README_uk.md) | [Deutsch](README_de.md) | [Italiano](README_it.md) | [日本語](README_ja.md) | **简体中文**

---

# pplaneX — 二维自治系统的定性与数值分析

**pplaneX** 是一款基于 Java 21 与 JavaFX 构建的高性能交互式桌面应用程序，用于二维自治常微分方程组（ODE）以及平面相图的定性分析与数值仿真：

$$x' = \frac{dx}{dt} = f(x, y)$$
$$y' = \frac{dy}{dt} = g(x, y)$$

受莱斯大学 **John C. Polking** 教授为 MATLAB 开发的经典教学工具 `pplane` 启发，**pplaneX** 从零重新构建，以提供流畅的交互体验、实时的响应渲染、连续的平移／缩放探索以及跨平台支持（Linux、Windows 和 macOS）。

---

## 1.4 版本更新内容

- **完整多语言支持（11 种语言）：** 界面、菜单、对话框、模型指南和文档均支持包括日语与简体中文在内的 11 种语言。
- **面向 macOS 架构的独立构建：** 提供适用于 Intel（`pplaneX-mac-intel.jar`）与 Apple Silicon（`pplaneX-mac-arm64.jar`）的专用包，以及 Linux 和 Windows 版本。
- **Wayland / KWin 说明与界面完善：** 补充了 Wayland / KWin 会话说明，并优化了相图与分析对话框。

---

## 安装与快速开始

**pplaneX** 以自包含可执行 JAR 文件形式分发，需要 **Java 21 (LTS) 或更高版本**。

如果您尚未安装 Java，或需要针对您操作系统（Windows、macOS 或 Linux）的分步安装指导，请参阅安装指南：

- **[安装指南 (简体中文)](INSTALL_zh.md)**

### 运行应用程序

安装 Java 21 或更高版本后，在终端中运行：

    java -jar pplaneX.jar

## Linux 桌面与 Wayland / KWin 说明

在运行 **Wayland** 的 Linux 桌面会话（例如 KDE Plasma / **KWin**）中，由于合成器窗口规则的限制，二级对话框或窗口定位的行为可能与 X11 略有不同。如果在 Wayland/KWin 下发现窗口位置或焦点异常，可尝试在 X11 会话下测试，或使用 `-Dglass.platform=gtk` / `GDK_BACKEND=x11` 启动以排查合成器行为。

## 致谢与许可证

本项目是基于原始 dfield 与 pplane 软件（版权归莱斯大学 John C. Polking 所有）及其各自 Java 版（Joel Castellanos）的教育扩展版本。本软件在尊重原作者工作的前提下非营利分发，供教育机构教学与研究使用。

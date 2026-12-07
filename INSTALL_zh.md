> **Language / Idioma:** [English](INSTALL.md) | [Português](INSTALL_pt_BR.md) | [Español](INSTALL_es.md) | [Français](INSTALL_fr.md) | [Русский](INSTALL_ru.md) | [Български](INSTALL_bg.md) | [Українська](INSTALL_uk.md) | [Deutsch](INSTALL_de.md) | [Italiano](INSTALL_it.md) | [日本語](INSTALL_ja.md) | **简体中文**

# 安装指南：pplaneX 与 dfieldX

本指南介绍如何在 Windows、macOS 和 Linux 上安装与运行 **pplaneX** 和 **dfieldX**。

这些应用程序需要 **Java 21 (LTS) 或更高版本**。无需预先安装 Java。本指南假设您的计算机尚未安装 Java。

---

## 1. 下载应用程序

从 GitHub 下载最新版本：
- **pplaneX:** https://tinyurl.com/pplanex-ufpr
- **dfieldX:** https://tinyurl.com/difieldx-ufpr

在 macOS 上，请选择与您的处理器架构对应的构建版本：
- **macOS Apple Silicon (`arm64` / M1–M4):** `pplaneX-mac-arm64.jar` / `dfieldX-mac-arm64.jar`
- **macOS Intel (`x86_64`):** `pplaneX-mac-intel.jar` / `dfieldX-mac-intel.jar`

将下载的 `.jar` 文件保存到便于日后查找的位置，例如桌面（Desktop）或下载（Downloads）文件夹。

---

## 2. Windows

### 第 A 部分：安装 Java
1. 打开 Web 浏览器并访问：https://adoptium.net/
2. 下载适用于 Windows x64 的 **Eclipse Temurin Java 21 LTS**。
3. 运行下载的安装程序。
4. 在“Custom Setup（自定义安装）”中，确保勾选 **“Add to PATH”** 和 **“Associate .jar files”**。
5. 完成安装。

### 第 B 部分：验证与运行
打开命令提示符（Command Prompt）并运行：

    java -version

支持 21 及以上的任何版本。运行应用程序：

    java -jar pplaneX.jar

*(或替换为 `dfieldX.jar`)*

---

## 3. macOS

### 第 A 部分：安装 Java
1. 访问 https://adoptium.net/
2. 下载适用于 macOS 的最新 **Java 21 LTS**。
  - *提示：* 请选择 `.dmg` 安装包（Intel Mac 为 `x64`，Apple Silicon M1/M2/M3/M4 为 `aarch64`）。
3. 运行下载的 `.dmg` 安装程序并按照屏幕提示完成安装。

### 第 B 部分：整理与运行（绕过 Gatekeeper 安全限制）
macOS 包含一项安全功能，会阻止来自未识别开发者的应用程序运行。首次运行时请按以下步骤操作：

1. **整理：** 将下载的 `pplaneX-mac-arm64.jar` / `pplaneX-mac-intel.jar`（以及对应的 `dfieldX` 文件）移动到 **应用程序（Applications）** 文件夹中。
2. 首次启动时 **请勿双击** `.jar` 文件。直接双击会导致 macOS 显示警告并阻止打开。
3. 改为 **右键单击**（或按住 Control 键单击）`.jar` 文件，并在上下文菜单中选择 **打开（Open）**。
4. 弹出确认对话框后，再次点击 **打开（Open）**。

*注意：此操作仅需执行一次。之后只需直接双击 `.jar` 文件即可正常启动应用程序。*

### 通过终端运行（替代方式）
如果您习惯使用命令行，请打开终端（Terminal）并运行对应架构的 JAR：

    java -jar /Applications/pplaneX-mac-arm64.jar

Intel Mac 请运行：

    java -jar /Applications/pplaneX-mac-intel.jar

---

## 4. Linux (Ubuntu, Debian, Linux Mint)

安装 Java：

    sudo apt update
    sudo apt install openjdk-21-jre

验证：

    java -version

运行：

    java -jar pplaneX.jar

---

## 5. Linux (Fedora, Rocky Linux, AlmaLinux)

安装 Java：

    sudo dnf install java-21-openjdk

验证：

    java -version

运行：

    java -jar pplaneX.jar

---

## 6. Linux (Arch Linux, Manjaro)

安装 Java：

    sudo pacman -S jre21-openjdk

验证：

    java -version

运行：

    java -jar pplaneX.jar

---

## 故障排除

### 双击 JAR 文件无反应
请从终端运行应用程序以查看系统输出：

    java -jar pplaneX.jar

### “Unsupported Class Version” 错误
您正在运行较旧版本的 Java。请安装 Java 21 或更高版本。

### Linux 下的 Wayland / KWin 行为说明
在使用 **Wayland** 的 Linux 桌面环境（例如带有 **KWin** 的 KDE Plasma）中，由于 Wayland 合成器的限制，模态对话框和子窗口的行为可能与 X11 略有不同。如果对话框或窗口在 Wayland/KWin 下未能按预期居中或获取焦点，可尝试使用 `GDK_BACKEND=x11` 运行，或在 X11 会话下进行测试。

### 应用程序无法启动
请检查 Java 版本：

    java -version

并将出现的错误信息连同 Java 版本一起报告给开发者。

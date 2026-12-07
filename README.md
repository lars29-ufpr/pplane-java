> **Language / Idioma:** **English** | [Português](README_pt_BR.md) | [Español](README_es.md) | [Français](README_fr.md) | [Русский](README_ru.md) | [Български](README_bg.md) | [Українська](README_uk.md) | [Deutsch](README_de.md) | [Italiano](README_it.md) | [日本語](README_ja.md) | [简体中文](README_zh.md)

---

# pplaneX — Qualitative and Numerical Analysis of 2D Autonomous Systems

**pplaneX** is a modern, high-performance interactive desktop application built with Java 21 and JavaFX for the qualitative and numerical analysis of two-dimensional autonomous systems of Ordinary Differential Equations (ODEs) and planar phase portraits:

$$x' = \frac{dx}{dt} = f(x, y)$$
$$y' = \frac{dy}{dt} = g(x, y)$$

Inspired by the classic educational tool `pplane` originally created by John C. Polking (Rice University) for MATLAB, **pplaneX** was re-engineered from the ground up to offer fluid user interaction, real-time responsive rendering, continuous pan/zoom exploration, and universal cross-platform support (Linux, Windows, and macOS).

---

## What's New in Version 1.4

- **Full Internationalization (11 Languages):** Interface, menus, dialogs, models guide, and documentation available in 11 languages, including Japanese and Simplified Chinese.
- **Architecture-Specific macOS Builds:** Dedicated builds for Intel (`pplaneX-mac-intel.jar`) and Apple Silicon (`pplaneX-mac-arm64.jar`) alongside Linux and Windows releases.
- **Wayland / KWin Notes & UI Polish:** Improved desktop notes for Wayland / KWin sessions and refined phase portrait / analysis dialogs.

---

## Installation & Quick Start

**pplaneX** is distributed as a self-contained executable JAR and requires **Java 21 (LTS) or newer**.

If you do not have Java installed or need step-by-step guidance for your operating system (Windows, macOS, or Linux), see our localized installation guides:

- **[Installation Guide (English)](INSTALL.md)**

### Running the Application

Once Java 21+ is installed, run from your terminal:

    java -jar pplaneX.jar

## Linux Desktop and Wayland / KWin Notes

On Linux sessions running **Wayland** (such as KDE Plasma with **KWin**), sub-dialogs or window positioning/focus behavior may differ slightly from X11 due to compositor rules. If you notice window placement or focus quirks under Wayland/KWin, try testing on an X11 session or launching with `-Dglass.platform=gtk` or `GDK_BACKEND=x11` to isolate compositor behavior.

## Credits and License

This project is an educational expansion based on the original dfield and pplane software (copyright John C. Polking, Rice University) and their respective Java versions (Joel Castellanos). Distributed for use in educational institutions, without profit, respecting the original authors' work.

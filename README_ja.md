> **Language / Idioma:** [English](README.md) | [Português](README_pt_BR.md) | [Español](README_es.md) | [Français](README_fr.md) | [Русский](README_ru.md) | [Български](README_bg.md) | [Українська](README_uk.md) | [Deutsch](README_de.md) | [Italiano](README_it.md) | **日本語** | [简体中文](README_zh.md)

---

# pplaneX — 2次元自律系常微分方程式の定性および数値解析

**pplaneX** は、Java 21 と JavaFX で構築された高性能なインタラクティブ・デスクトップアプリケーションであり、2次元自律系常微分方程式（ODE）および平面相図の定性解析と数値シミュレーションを行います：

$$x' = \frac{dx}{dt} = f(x, y)$$
$$y' = \frac{dy}{dt} = g(x, y)$$

ライス大学の **John C. Polking** 教授が MATLAB 用に開発した古典的教育ツール `pplane` に着想を得て、**pplaneX** は滑らかな操作性、リアルタイムの応答描画、連続的なパン／ズーム探索、そしてクロスプラットフォーム対応（Linux、Windows、macOS）を実現するためにゼロから再構築されました。

---

## バージョン 1.4 の新機能

- **完全多言語対応（11 言語）：** 日本語および簡体字中国語を含む 11 言語でインターフェース、メニュー、ダイアログ、モデルガイド、ドキュメントを提供。
- **macOS アーキテクチャ別ビルド：** Intel 向け（`pplaneX-mac-intel.jar`）および Apple Silicon 向け（`pplaneX-mac-arm64.jar`）の専用パッケージに加え、Linux および Windows 版を配布。
- **Wayland / KWin に関する補足と改善：** Wayland / KWin 環境向けの説明を追加し、相図・解析ダイアログを改善。

---

## インストールとクイックスタート

**pplaneX** は自己完結型の実行可能 JAR として配布されており、**Java 21 (LTS) 以上** が必要です。

Java が未インストールの場合や、お使いのオペレーティングシステム（Windows、macOS、Linux）ごとの詳しい手順が必要な場合は、インストールガイドをご覧ください：

- **[インストールガイド (日本語)](INSTALL_ja.md)**

### アプリケーションの実行

Java 21 以上をインストールした後、ターミナルから次のコマンドを実行します：

    java -jar pplaneX.jar

## Linux デスクトップおよび Wayland / KWin に関する注意

**Wayland** を使用する Linux セッション（KDE Plasma / **KWin** など）では、コンポジタの仕様により、サブダイアログやウィンドウの配置・フォーカス動作が X11 と若干異なる場合があります。Wayland/KWin 環境でウィンドウの位置やフォーカスに違和感を覚えた場合は、X11 セッションで試すか、`-Dglass.platform=gtk` または `GDK_BACKEND=x11` を指定して起動することでコンポジタの挙動を切り分けることができます。

## クレジットとライセンス

本プロジェクトは、オリジナルの dfield および pplane ソフトウェア（著作権：John C. Polking、ライス大学）ならびにそれぞれの Java 版（Joel Castellanos）に基づく教育目的の拡張版です。原著作者の業績を尊重し、非営利で教育機関において利用されることを目的として配布されています。

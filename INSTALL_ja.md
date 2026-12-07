> **Language / Idioma:** [English](INSTALL.md) | [Português](INSTALL_pt_BR.md) | [Español](INSTALL_es.md) | [Français](INSTALL_fr.md) | [Русский](INSTALL_ru.md) | [Български](INSTALL_bg.md) | [Українська](INSTALL_uk.md) | [Deutsch](INSTALL_de.md) | [Italiano](INSTALL_it.md) | **日本語** | [简体中文](INSTALL_zh.md)

# インストールガイド：pplaneX および dfieldX

このガイドでは、Windows、macOS、および Linux 上で **pplaneX** と **dfieldX** をインストールして実行する方法を説明します。

これらのアプリケーションには **Java 21 (LTS) 以上** が必要です。事前の Java インストールは不要です。このガイドでは、お使いのコンピュータにまだ Java がインストールされていないことを前提としています。

---

## 1. アプリケーションのダウンロード

GitHub から最新リリースをダウンロードします：
- **pplaneX:** https://tinyurl.com/pplanex-ufpr
- **dfieldX:** https://tinyurl.com/difieldx-ufpr

macOS では、プロセッサのアーキテクチャに合わせたビルドを選択してください：
- **macOS Apple Silicon (`arm64` / M1–M4):** `pplaneX-mac-arm64.jar` / `dfieldX-mac-arm64.jar`
- **macOS Intel (`x86_64`):** `pplaneX-mac-intel.jar` / `dfieldX-mac-intel.jar`

ダウンロードした `.jar` ファイルは、デスクトップやダウンロードフォルダなど、後で見つけやすい場所に保存してください。

---

## 2. Windows

### パート A：Java のインストール
1. Web ブラウザを開き、https://adoptium.net/ にアクセスします。
2. Windows x64 用の **Eclipse Temurin Java 21 LTS** をダウンロードします。
3. ダウンロードしたインストーラーを実行します。
4. 「Custom Setup（カスタムセットアップ）」で、**「Add to PATH」** と **「Associate .jar files」** が有効になっていることを確認します。
5. インストールを完了します。

### パート B：確認と実行
コマンドプロンプトを開き、次を実行します：

    java -version

バージョン 21 以上であればすべてサポートされています。アプリケーションを実行するには：

    java -jar pplaneX.jar

*(または `dfieldX.jar` に置き換えてください)*

---

## 3. macOS

### パート A：Java のインストール
1. https://adoptium.net/ にアクセスします。
2. macOS 用の最新 **Java 21 LTS** をダウンロードします。
  - *ヒント：* `.dmg` インストーラーを選択してください（Intel Mac は `x64`、Apple Silicon M1/M2/M3/M4 は `aarch64`）。
3. ダウンロードした `.dmg` インストーラーを実行し、画面の指示に従います。

### パート B：整理と実行（Gatekeeper の許可）
macOS には、未確認の開発元からのアプリケーションをブロックするセキュリティ機能があります。初回起動時は次の手順に従ってください：

1. **整理：** ダウンロードした `pplaneX-mac-arm64.jar` / `pplaneX-mac-intel.jar`（および `dfieldX` 版）を **アプリケーション（Applications）** フォルダに移動します。
2. 初回は `.jar` ファイルを **ダブルクリックしないでください**。ダブルクリックすると警告が表示されて開けません。
3. 代わりに、`.jar` ファイルを **右クリック**（または Control キーを押しながらクリック）し、コンテキストメニューから **開く（Open）** を選択します。
4. 確認ダイアログが表示されたら、もう一度 **開く（Open）** をクリックします。

*注：この操作が必要なのは初回のみです。2回目以降は、`.jar` ファイルをダブルクリックするだけで通常通り起動できます。*

### ターミナルからの実行（代替方法）
コマンドラインを使用する場合は、ターミナルを開いてお使いの Mac のアーキテクチャに対応する JAR を実行します：

    java -jar /Applications/pplaneX-mac-arm64.jar

Intel Mac の場合：

    java -jar /Applications/pplaneX-mac-intel.jar

---

## 4. Linux (Ubuntu, Debian, Linux Mint)

Java のインストール：

    sudo apt update
    sudo apt install openjdk-21-jre

確認：

    java -version

実行：

    java -jar pplaneX.jar

---

## 5. Linux (Fedora, Rocky Linux, AlmaLinux)

Java のインストール：

    sudo dnf install java-21-openjdk

確認：

    java -version

実行：

    java -jar pplaneX.jar

---

## 6. Linux (Arch Linux, Manjaro)

Java のインストール：

    sudo pacman -S jre21-openjdk

確認：

    java -version

実行：

    java -jar pplaneX.jar

---

## トラブルシューティング

### JAR ファイルをダブルクリックしても何も起きない場合
ターミナルからアプリケーションを実行して出力を確認してください：

    java -jar pplaneX.jar

### "Unsupported Class Version" エラー
古いバージョンの Java を実行しています。Java 21 以上をインストールしてください。

### Linux における Wayland / KWin の動作について
**Wayland** を使用している Linux デスクトップ（**KWin** を搭載した KDE Plasma など）では、Wayland コンポジタの制限により、モーダルダイアログや子ウィンドウの動作が X11 と若干異なる場合があります。Wayland/KWin 環境でダイアログやウィンドウが中央に配置されない、または期待通りにフォーカスされない場合は、`GDK_BACKEND=x11` を指定して実行するか、X11 セッションで試してください。

### アプリケーションが起動しない場合
Java のバージョンを確認してください：

    java -version

表示されたエラーメッセージを Java のバージョンとあわせて開発者に報告してください。

> **Language / Idioma:** [English](INSTALL.md) | **Português** | [Español](INSTALL_es.md) | [Français](INSTALL_fr.md) | [Русский](INSTALL_ru.md) | [Български](INSTALL_bg.md) | [Українська](INSTALL_uk.md) | [Deutsch](INSTALL_de.md) | [Italiano](INSTALL_it.md) | [日本語](INSTALL_ja.md) | [简体中文](INSTALL_zh.md)

# Guia de Instalação: pplaneX e dfieldX

Este guia explica como instalar e executar **pplaneX** e **dfieldX** no Windows, macOS e Linux.

Estes aplicativos exigem **Java 21 (LTS)** ou superior. Nenhuma instalação prévia do Java é necessária. Este guia pressupõe que o Java ainda não esteja instalado no seu computador.

---

## 1. Baixar o Aplicativo

Baixe a versão mais recente no GitHub:
- **pplaneX:** https://tinyurl.com/pplanex-ufpr
- **dfieldX:** https://tinyurl.com/difieldx-ufpr

No macOS, escolha o pacote correspondente à arquitetura do seu processador:
- **macOS Apple Silicon (`arm64` / M1–M4):** `pplaneX-mac-arm64.jar` / `dfieldX-mac-arm64.jar`
- **macOS Intel (`x86_64`):** `pplaneX-mac-intel.jar` / `dfieldX-mac-intel.jar`

Salve o arquivo `.jar` baixado em um local fácil de encontrar, como a Área de Trabalho ou a pasta Downloads.

---

## 2. Windows

### Parte A: Instalar o Java
1. Abra o navegador e acesse: https://adoptium.net/
2. Baixe o **Eclipse Temurin Java 21 LTS** para Windows x64.
3. Execute o instalador baixado.
4. Em "Custom Setup", certifique-se de que **"Add to PATH"** e **"Associate .jar files"** estejam marcados.
5. Conclua a instalação.

### Parte B: Verificar e Executar
Abra o Prompt de Comando e execute:

    java -version

Qualquer versão 21 ou superior é suportada. Para executar o aplicativo:

    java -jar pplaneX.jar

*(ou substitua por `dfieldX.jar`)*

---

## 3. macOS

### Parte A: Instalar o Java
1. Acesse https://adoptium.net/
2. Baixe o **Java 21 LTS** mais recente para macOS.
  - *Dica:* Escolha o instalador `.dmg` (`x64` para Macs Intel ou `aarch64` para Apple Silicon M1/M2/M3/M4).
3. Execute o instalador `.dmg` baixado e siga as instruções na tela.

### Parte B: Organizar e Executar (Contornando o Gatekeeper)
O macOS possui um recurso de segurança que bloqueia aplicativos de desenvolvedores não identificados. Siga estes passos na primeira execução:

1. **Organize:** Mova os arquivos `pplaneX-mac-arm64.jar` / `pplaneX-mac-intel.jar` (e equivalentes do `dfieldX`) para a pasta **Aplicativos** (`Applications`).
2. **Não dê duplo clique** no arquivo `.jar` na primeira vez. Se fizer isso, o macOS exibirá um aviso e impedirá a abertura.
3. Em vez disso, **clique com o botão direito** (ou Control+clique) no arquivo `.jar` e escolha **Abrir** no menu.
4. Uma caixa de diálogo pedirá confirmação. Clique em **Abrir** novamente.

*Nota: Você só precisa fazer isso uma vez. Nas execuções seguintes, basta dar duplo clique no `.jar` para abrir normalmente.*

### Executar via Terminal (Alternativa)
Se preferir a linha de comando, abra o Terminal e execute o JAR da arquitetura do seu Mac:

    java -jar /Applications/pplaneX-mac-arm64.jar

ou em Macs Intel:

    java -jar /Applications/pplaneX-mac-intel.jar

---

## 4. Linux (Ubuntu, Debian, Linux Mint)

Instalar o Java:

    sudo apt update
    sudo apt install openjdk-21-jre

Verificar:

    java -version

Executar:

    java -jar pplaneX.jar

---

## 5. Linux (Fedora, Rocky Linux, AlmaLinux)

Instalar o Java:

    sudo dnf install java-21-openjdk

Verificar:

    java -version

Executar:

    java -jar pplaneX.jar

---

## 6. Linux (Arch Linux, Manjaro)

Instalar o Java:

    sudo pacman -S jre21-openjdk

Verificar:

    java -version

Executar:

    java -jar pplaneX.jar

---

## Solução de Problemas

### Nada Acontece ao Dar Duplo Clique no Arquivo JAR
Execute o aplicativo pelo terminal para ver a saída do sistema:

    java -jar pplaneX.jar

### Erro "Unsupported Class Version"
Você está usando uma versão antiga do Java. Instale o Java 21 ou superior.

### Comportamento no Linux com Wayland / KWin
Em ambientes desktop Linux com **Wayland** (como KDE Plasma com **KWin**), diálogos modais ou janelas filhas podem ter comportamento ligeiramente diferente do X11 por restrições do compositor. Se um diálogo ou janela não centralizar ou não receber foco como esperado no Wayland/KWin, tente executar com `GDK_BACKEND=x11` ou testar em uma sessão X11.

### O Aplicativo Não Inicia
Verifique a versão do Java:

    java -version

Informe as mensagens de erro junto com a versão do Java ao desenvolvedor.

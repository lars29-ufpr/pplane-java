> **Language / Idioma:** [English](README.md) | **Português** | [Español](README_es.md) | [Français](README_fr.md) | [Русский](README_ru.md) | [Български](README_bg.md) | [Українська](README_uk.md) | [Deutsch](README_de.md) | [Italiano](README_it.md) | [日本語](README_ja.md) | [简体中文](README_zh.md)

---

# pplaneX — Análise Qualitativa e Numérica de Sistemas Autônomos 2D

**pplaneX** é um aplicativo desktop interativo e de alto desempenho desenvolvido em Java 21 e JavaFX para a análise qualitativa e numérica de sistemas bidimensionais autônomos de Equações Diferenciais Ordinárias (EDOs) e retratos de fase no plano:

$$x' = \frac{dx}{dt} = f(x, y)$$
$$y' = \frac{dy}{dt} = g(x, y)$$

Inspirado na ferramenta educacional clássica `pplane` criada originalmente por John C. Polking (Rice University) para o MATLAB, o **pplaneX** foi reengenharia do zero para oferecer interação fluida, renderização responsiva em tempo real, exploração contínua com pan/zoom e suporte multiplataforma (Linux, Windows e macOS).

---

## Novidades da Versão 1.4

- **Internacionalização Completa (11 Idiomas):** Interface, menus, diálogos, guia de modelos e documentação disponíveis em 11 idiomas, incluindo japonês e mandarim simplificado.
- **Pacotes por Arquitetura no macOS:** Compilações dedicadas para Intel (`pplaneX-mac-intel.jar`) e Apple Silicon (`pplaneX-mac-arm64.jar`), além dos pacotes para Linux e Windows.
- **Notas de Wayland / KWin e Refinamentos:** Orientações específicas para sessões Wayland / KWin e ajustes nos diálogos de análise e retrato de fase.

---

## Instalação e Início Rápido

O **pplaneX** é distribuído como um JAR executável autocontido e exige **Java 21 (LTS) ou superior**.

Se você ainda não tem o Java instalado ou precisa do passo a passo para o seu sistema operacional (Windows, macOS ou Linux), consulte o guia de instalação:

- **[Guia de Instalação (Português)](INSTALL_pt_BR.md)**

### Executando o Aplicativo

Com o Java 21+ instalado, execute no terminal:

    java -jar pplaneX.jar

## Notas sobre Desktop Linux e Wayland / KWin

Em sessões Linux com **Wayland** (como KDE Plasma com **KWin**), o comportamento de subdiálogos, posicionamento de janelas ou foco pode diferir levemente do X11 por regras do compositor. Se notar alguma peculiaridade de janela ou foco no Wayland/KWin, teste em sessão X11 ou inicie com `-Dglass.platform=gtk` ou `GDK_BACKEND=x11` para isolar o comportamento do compositor.

## Créditos e Licença

Este projeto é uma expansão educacional baseada nos softwares originais dfield e pplane (copyright John C. Polking, Rice University) e em suas respectivas versões em Java (Joel Castellanos). Distribuído para uso em instituições de ensino, sem fins lucrativos, respeitando o trabalho dos autores originais.

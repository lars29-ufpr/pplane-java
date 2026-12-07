> **Language / Idioma:** [English](INSTALL.md) | [Português](INSTALL_pt_BR.md) | [Español](INSTALL_es.md) | [Français](INSTALL_fr.md) | [Русский](INSTALL_ru.md) | **Български** | [Українська](INSTALL_uk.md) | [Deutsch](INSTALL_de.md) | [Italiano](INSTALL_it.md) | [日本語](INSTALL_ja.md) | [简体中文](INSTALL_zh.md)

# Ръководство за инсталиране: pplaneX и dfieldX

Това ръководство обяснява как да инсталирате и стартирате **pplaneX** и **dfieldX** на Windows, macOS и Linux.

Тези приложения изискват **Java 21 (LTS)** или по-нова версия. Не е необходима предварителна инсталация на Java. Това ръководство предполага, че Java все още не е инсталирана на вашия компютър.

---

## 1. Изтегляне на приложението

Изтеглете най-новата версия от GitHub:
- **pplaneX:** https://tinyurl.com/pplanex-ufpr
- **dfieldX:** https://tinyurl.com/difieldx-ufpr

Запазете изтегления `.jar` файл на място, където лесно можете да го намерите по-късно, например на вашия Работен плот или в папката "Изтегляния".

---

## 2. Windows

### Част A: Инсталиране на Java
1. Отворете уеб браузъра си и посетете: https://adoptium.net/
2. Изтеглете **Eclipse Temurin Java 21 LTS** за Windows x64.
3. Стартирайте изтегления инсталатор.
4. На екрана "Custom Setup" (Персонализирана инсталация) се уверете, че опциите **"Add to PATH"** (Добавяне към PATH) и **"Associate .jar files"** (Свързване на .jar файлове) са активирани.
5. Завършете инсталацията.

### Част B: Проверка и стартиране
Отворете Command Prompt (Команден ред) и изпълнете:
```bash
java -version
```
Поддържа се всяка версия 21 или по-нова. За да стартирате приложението:
```bash
java -jar pplaneX.jar
```
*(или заменете с `dfieldX.jar`)*

---

## 3. macOS

### Част A: Инсталиране на Java
1. Посетете https://adoptium.net/
2. Изтеглете най-новата **Java 21 LTS** за macOS.
   * *Съвет:* Изберете `.dmg` инсталатор (напр. `jdk-21_macos-x64_bin.dmg` за Mac с Intel процесор, или еквивалента `aarch64` за Apple Silicon M1/M2/M3/M4).
3. Стартирайте изтегления `.dmg` инсталатор и следвайте инструкциите на екрана.

### Част B: Организиране и стартиране (Заобикаляне на Gatekeeper)
macOS включва функция за сигурност, която блокира приложения от неидентифицирани разработчици. Следвайте тези стъпки при първото стартиране:

1. **Организиране:** За по-добра организация преместете изтеглените файлове `pplaneX.jar` и `dfieldX.jar` във вашата папка **Applications** (Приложения).
2. **Не щраквайте два пъти** върху `.jar` файла първия път. Ако го направите, macOS ще покаже предупреждение и ще предотврати отварянето му.
3. Вместо това **щракнете с десния бутон** (или Control-щракване) върху `.jar` файла и изберете **Open** (Отваряне) от контекстното меню.
4. Ще се появи диалогов прозорец с искане за потвърждение. Щракнете отново върху **Open**.

*Забележка: Трябва да направите това само веднъж. За всички последващи използвания можете просто да щракнете два пъти върху `.jar` файла, за да стартирате приложението нормално.*

### Стартиране чрез терминал (Алтернатива)
Ако предпочитате командния ред, отворете Terminal и изпълнете:
```bash
java -jar /Applications/pplaneX.jar
```

> macOS builds are split by architecture: `pplaneX-mac-arm64.jar` / `dfieldX-mac-arm64.jar` (`arm64` / Apple Silicon M1–M4) and `pplaneX-mac-intel.jar` / `dfieldX-mac-intel.jar` (`x86_64`). Launch via Terminal with `java -jar pplaneX-mac-arm64.jar` or `java -jar pplaneX-mac-intel.jar`.

---

## 4. Linux (Ubuntu, Debian, Linux Mint)

Инсталиране на Java:
```bash
sudo apt update
sudo apt install openjdk-21-jre
```
Проверка:
```bash
java -version
```
Стартиране:
```bash
java -jar pplaneX.jar
```

---

## 5. Linux (Fedora, Rocky Linux, AlmaLinux)

Инсталиране на Java:
```bash
sudo dnf install java-21-openjdk
```
Проверка:
```bash
java -version
```
Стартиране:
```bash
java -jar pplaneX.jar
```

---

## 6. Linux (Arch Linux, Manjaro)

Инсталиране на Java:
```bash
sudo pacman -S jre21-openjdk
```
Проверка:
```bash
java -version
```
Стартиране:
```bash
java -jar pplaneX.jar
```

---

## Отстраняване на неизправности

### Нищо не се случва при двукратно щракване върху JAR файла
Стартирайте приложението от терминал, за да видите системния изход:
```bash
java -jar pplaneX.jar
```

### Грешка "Unsupported Class Version"
Използвате стара версия на Java. Инсталирайте Java 21 или по-нова версия.

### Приложението не успява да стартира
Проверете версията си на Java:
```bash
java -version
```
Съобщете за всякакви съобщения за грешка заедно с версията си на Java на разработчика.

> **Language / Idioma:** [English](INSTALL.md) | [Português](INSTALL_pt_BR.md) | [Español](INSTALL_es.md) | [Français](INSTALL_fr.md) | [Русский](INSTALL_ru.md) | [Български](INSTALL_bg.md) | **Українська** | [Deutsch](INSTALL_de.md) | [Italiano](INSTALL_it.md) | [日本語](INSTALL_ja.md) | [简体中文](INSTALL_zh.md)

# Посібник зі встановлення: pplaneX та dfieldX

Цей посібник пояснює, як встановити та запустити **pplaneX** та **dfieldX** на Windows, macOS та Linux.

Ці застосунки вимагають **Java 21 (LTS)** або новішої версії. Попередня установка Java не потрібна. Цей посібник передбачає, що Java ще не встановлена на вашому комп'ютері.

---

## 1. Завантаження застосунку

Завантажте останню версію з GitHub:
- **pplaneX:** https://tinyurl.com/pplanex-ufpr
- **dfieldX:** https://tinyurl.com/difieldx-ufpr

Збережіть завантажений файл `.jar` у місці, де ви зможете легко його знайти пізніше, наприклад, на вашому Робочому столі або в папці «Завантаження» (Downloads).

---

## 2. Windows

### Частина A: Встановлення Java
1. Відкрийте веббраузер і перейдіть за адресою: https://adoptium.net/
2. Завантажте **Eclipse Temurin Java 21 LTS** для Windows x64.
3. Запустіть завантажений інсталятор.
4. На екрані «Custom Setup» (Користувацьке встановлення) переконайтеся, що ввімкнено параметри **«Add to PATH»** (Додати до PATH) та **«Associate .jar files»** (Пов'язати файли .jar).
5. Завершіть встановлення.

### Частина B: Перевірка та запуск
Відкрийте Командний рядок (Command Prompt) і виконайте:
```bash
java -version
```
Підтримується будь-яка версія 21 або новіша. Щоб запустити застосунок:
```bash
java -jar pplaneX.jar
```
*(або замініть на `dfieldX.jar`)*

---

## 3. macOS

### Частина A: Встановлення Java
1. Перейдіть за адресою https://adoptium.net/
2. Завантажте найновішу **Java 21 LTS** для macOS.
   * *Порада:* Вибирайте інсталятор `.dmg` (наприклад, `jdk-21_macos-x64_bin.dmg` для Mac із процесором Intel або еквівалент `aarch64` для Apple Silicon M1/M2/M3/M4).
3. Запустіть завантажений інсталятор `.dmg` і дотримуйтесь інструкцій на екрані.

### Частина B: Організація та запуск (Обхід Gatekeeper)
macOS містить функцію безпеки, яка блокує застосунки від неідентифікованих розробників. Виконайте ці дії під час першого запуску:

1. **Організація:** Для кращої організації перемістіть завантажені файли `pplaneX.jar` та `dfieldX.jar` до вашої папки **Програми** (Applications).
2. **Не клацайте двічі** на файлі `.jar` першого разу. Якщо ви це зробите, macOS покаже попередження і не дозволить його відкрити.
3. Натомість **клацніть правою кнопкою миші** (або Control-клік) на файлі `.jar` і виберіть **Відкрити** (Open) у контекстному меню.
4. З'явиться діалогове вікно з проханням підтвердити дію. Знову натисніть **Відкрити**.

*Примітка: Це потрібно зробити лише один раз. Для всіх наступних запусків ви можете просто двічі клацнути файл `.jar`, щоб запустити застосунок у звичайному режимі.*

### Запуск через Термінал (Альтернатива)
Якщо ви віддаєте перевагу командному рядку, відкрийте Термінал і виконайте:
```bash
java -jar /Applications/pplaneX.jar
```

> macOS builds are split by architecture: `pplaneX-mac-arm64.jar` / `dfieldX-mac-arm64.jar` (`arm64` / Apple Silicon M1–M4) and `pplaneX-mac-intel.jar` / `dfieldX-mac-intel.jar` (`x86_64`). Launch via Terminal with `java -jar pplaneX-mac-arm64.jar` or `java -jar pplaneX-mac-intel.jar`.

---

## 4. Linux (Ubuntu, Debian, Linux Mint)

Встановлення Java:
```bash
sudo apt update
sudo apt install openjdk-21-jre
```
Перевірка:
```bash
java -version
```
Запуск:
```bash
java -jar pplaneX.jar
```

---

## 5. Linux (Fedora, Rocky Linux, AlmaLinux)

Встановлення Java:
```bash
sudo dnf install java-21-openjdk
```
Перевірка:
```bash
java -version
```
Запуск:
```bash
java -jar pplaneX.jar
```

---

## 6. Linux (Arch Linux, Manjaro)

Встановлення Java:
```bash
sudo pacman -S jre21-openjdk
```
Перевірка:
```bash
java -version
```
Запуск:
```bash
java -jar pplaneX.jar
```

---

## Усунення несправностей

### Нічого не відбувається при подвійному клацанні на файлі JAR
Запустіть застосунок з термінала, щоб побачити системний вивід:
```bash
java -jar pplaneX.jar
```

### Помилка "Unsupported Class Version"
Ви використовуєте стару версію Java. Встановіть Java 21 або новішу версію.

### Застосунок не запускається
Перевірте вашу версію Java:
```bash
java -version
```
Повідомте розробнику про будь-які повідомлення про помилки разом із вашою версією Java.

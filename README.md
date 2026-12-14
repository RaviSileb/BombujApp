# BombujApp

BombujApp

BombujApp is a native Android media browser and extractor application built with Kotlin, Jetpack Compose, Media3 ExoPlayer, OkHttp, Jsoup, and Hilt.
- `:app`
- `:core:network`

## Technické informace

_Doplněno při auditu dokumentace 2026-12-14 (automaticky ověřeno ze stromu repozitáře, jazyků a workflow). Původní text výše zůstal zachován._

- **Repozitář:** [RaviSileb/BombujApp](https://github.com/RaviSileb/BombujApp) · viditelnost PUBLIC · poslední push 2026-12-09
- **Jazyky:** Kotlin 5302 B
- **Velikost:** 28 souborů · 1 commitů (včetně datových snapshotů, pokud jde o datový repo)
- **CI:** žádný GitHub Actions workflow v repu

### Struktura

```text
.gitignore
README.md
app
build.gradle.kts
core
feature
gradle.properties
gradle
gradlew
gradlew.bat
settings.gradle.kts
```

### Build a spuštění

```bash
./gradlew assembleDebug   # debug APK (případně modul dle struktury repa)
./gradlew testDebugUnitTest
```
Instalace na zařízení: `adb install -r app/build/outputs/apk/debug/app-debug.apk` (cestu ověř podle modulu).

### Testy

V tomto repozitáři nebyly nalezeny automatické testy. Ověření je zatím ruční, případně přes GitHub Actions workflow níže. Nové testy doplňuj přednostně na fixture datech.

### Konfigurace a bezpečnost

Tajné hodnoty (API klíče, hesla, signing) nikdy nepatří do gitu — používej proměnné prostředí, `.env` mimo repo (vzor `.env.example`, pokud existuje), GitHub Secrets v CI a na Androidu Android Keystore. Konkrétní proměnné hledej v konfiguračních souborech repa.

### Související repozitáře

Přehled všech repozitářů účtů IvarBeIis a RaviSileb, srovnání vývoje a kuchařka: [RaviSileb/seznam_repo](https://github.com/RaviSileb/seznam_repo).

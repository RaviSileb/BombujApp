# BombujApp

BombujApp is a native Android media browser and extractor application built with Kotlin, Jetpack Compose, Media3 ExoPlayer, OkHttp, Jsoup, and Hilt.

## Modules

- `:app`
- `:core:network`
- `:core:scraper`
- `:core:player`
- `:core:download`
- `:feature:browser`
- `:feature:player_ui`

## Build

```bash
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
export ANDROID_HOME=/home/ivar/Android/Sdk
./gradlew assembleRelease
```

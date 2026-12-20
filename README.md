# BerryGram

BerryGram is an unofficial Android messaging app that uses the Telegram API. This repository contains the `1.0.0-beta.2` development build. The app targets Android 13 and newer. Product requirements and the current development state are recorded in [ROADMAP.md](ROADMAP.md) and [PROGRESS.md](PROGRESS.md).

## Building for development

Install JDK 17 and set `JAVA_HOME` and `ANDROID_HOME`. Use the checked-in Gradle wrapper (9.9.2, Android Gradle Plugin 9.5.2). Install Android Platform 36, Build Tools 36.0.0, NDK 27.2.12479018 for Telegram core, NDK 28.2.13676358 for Media3's effect module, and CMake 3.22.1. Accept the applicable SDK licenses. Initialize submodules at the revisions recorded by Git and build the standalone debug variant.

```sh
git submodule update --init --recursive --depth 1
./gradlew :TMessagesProj_AppStandalone:assembleAfatDebug
```

The debug package uses `org.berrygram.android.debug` and Android's local debug signing key.

To enable sign-in, open **API development tools** at `my.telegram.org` with the account that owns the BerryGram API application. Set its positive `api_id` as `BERRYGRAM_TELEGRAM_API_ID` and its 32-character hexadecimal `api_hash` as `BERRYGRAM_TELEGRAM_API_HASH`. Store the two shell assignments in a private file outside the checkout, for example `~/.config/berrygram/telegram-api.env` with permissions `600`. Load it into the build environment and rebuild the APK.

```sh
(
    set -a
    . "$HOME/.config/berrygram/telegram-api.env"
    set +a
    ./gradlew :TMessagesProj_AppStandalone:assembleAfatDebug \
        -Pandroid.injected.build.abi=arm64-v8a -Pandroid.buildOnlyTargetAbi=true \
        -Pandroid.injected.testOnly=false
)
```

Telegram clients embed the pair in the APK. Keep the configuration file out of Git and build logs. Debug APKs assembled without the pair can show the welcome screen and will prompt for a configured build when sign-in is selected. [Obtain a Telegram API ID](https://core.telegram.org/api/obtaining_api_id).

For FCM tests, add your Firebase project's `google-services.json` at `TMessagesProj_AppStandalone/google-services.json`. Include Firebase app registrations for the package IDs you intend to build.

## Release configuration

The GitHub distribution variant is `:TMessagesProj_AppStandalone:assembleAfatStandalone` with package `org.berrygram.android`. It requires the Telegram and Firebase inputs above and a private keystore outside the source tree. Pass its absolute path through `BERRYGRAM_KEYSTORE`, along with `BERRYGRAM_KEY_ALIAS`, `BERRYGRAM_STORE_PASSWORD`, and `BERRYGRAM_KEY_PASSWORD` in the private build environment. Preserve the production signer across releases.

## Source and license

The baseline is [Telegram Android 13.4.6 at `4a0740dc`](https://github.com/TelegramMessenger/Telegram-Android/commit/4a0740dc2a41e53bbb563eee9dafdcf3999bb8d7). Telegram's code is distributed under the [GNU General Public License, version 2](LICENSE). Consult the component notices and licenses for third-party source and assets. Keep the exact sources, submodule revisions and applicable notices available with each distributed BerryGram version. [Telegram API terms](https://core.telegram.org/api/terms).

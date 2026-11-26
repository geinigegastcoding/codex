VEILSHARD — DEVELOPMENT PROJECT

Veilshard is an original, single-player, turn-based monster-hunting RPG for Android. Four regions each end in a distinct guardian. After the story there are further hunts. The game does not require an account or network connection for gameplay or saving.

HOW TO PLAY

At camp, start the next hunt. Read the enemy's next intent before acting. Strike and Guard build focus; a discipline uses two focus; a Finisher uses three. Using a potion also takes a turn. Ward absorbs incoming attacks, and Rip's bleed bypasses enemy ward. Each victory grants experience and shards. Levels give permanent talent points; guardians offer a choice of permanent relics. Disciplines can be switched freely at camp.

If defeated, you keep experience, shards, talents and relics. Health is restored and you receive at least two potions. Your current hunt can be attempted again. Between hunts, shards buy rest or potions. The Options screen contains a field guide and a sound-effects switch.

LOCAL SAVES

Every completed action is saved to app-private storage with an atomic write. A separate previous valid generation is retained and used if the primary save is damaged. The game warns if it recovers an older save or cannot save. A forced-stop test and a damaged-primary recovery test were performed on an Android emulator.

There is no cloud save or export. Uninstalling the app or clearing its data deletes its local saves. Installing a release build signed with a different key or changing the package ID may require uninstalling the development build and would therefore remove that save. Keep the development app installed if you want to preserve its data.

DEVELOPMENT APK

The installable, debug-signed APK is dist/Veilshard-dev.apk (also generated as app/build/outputs/apk/debug/app-debug.apk). It uses Google's TEST AdMob IDs. The Google Play product key is not configured, so purchases are not available in this build. No app or account has been published. See RELEASE.txt before preparing any release.

BUILD

Requirements: JDK 17, Android SDK platform 37, Android SDK Build Tools 36.0.0, and the Gradle/plugin/dependency versions specified by the project. With the dependencies already cached on the machine used for development:

  PowerShell:
  $env:ANDROID_HOME = 'C:\Temp\LanternPostSdkAlias-20261031'
  .\gradlew.bat --offline assembleDebug

Use the actual SDK path on another machine. The Gradle wrapper can otherwise download Gradle, and Android Studio/Gradle can download SDK components and dependencies. Some of those downloads may exceed 100 MB: check their size and obtain the owner's permission before downloading them. No large download was needed for this build.

Run the pure-Java rules checks with tests/run-rules.ps1. tests/emulator_campaign.py exercises the actual Android interface on a designated emulator, offline. It deliberately clears this app's data only after the explicit --reset-test-data flag; do not run it against a save you want to keep.

ART AND AUDIO

The region, creature, guardian and hunter images were generated specifically for this game. ASSETS.txt records their exact prompts and paths. Sound effects were synthesized for this project by tools/generate_audio.py. No assets, code, concept or design system were taken from Wick & Way, Lantern Post, Kennis, or another local project.

VALIDATION AND LIMITS

See VALIDATION.txt for the exact tests and their limits. In particular, automated interactions and simulations are not human playtesting, and real ad delivery, consent forms, billing, restoration and refunds have not been tested with configured accounts.

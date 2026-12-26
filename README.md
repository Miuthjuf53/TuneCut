<div align="center">
  <img src="app/src/main/res/drawable-nodpi/tunecut_logo.png" width="128" alt="TuneCut logo" />

  <h1>TuneCut</h1>

  <p>A beautiful YouTube Music player with a creator studio built in.</p>

  <p>
    <a href="https://github.com/Miuthjuf53/TuneCut/releases/latest">
      <img src="https://img.shields.io/github/v/release/Miuthjuf53/TuneCut?style=for-the-badge&labelColor=0d1117" alt="Latest Release" />
    </a>
    <a href="LICENSE">
      <img src="https://img.shields.io/github/license/Miuthjuf53/TuneCut?style=for-the-badge&labelColor=0d1117" alt="License" />
    </a>
    <a href="https://github.com/Miuthjuf53/TuneCut/releases">
      <img src="https://img.shields.io/github/downloads/Miuthjuf53/TuneCut/total?style=for-the-badge&labelColor=0d1117" alt="Total Downloads" />
    </a>
  </p>
</div>

TuneCut is an Android YouTube Music player based on Metrolist, with Clip Studio built in — pick the best part of a song, choose a theme, and render a finished lyric video ready to upload. Built and owned by Junayed Islam Shanto (Bangladesh).

## Screenshots

### Music Player
<p align="center">
  <img src="https://raw.githubusercontent.com/MetrolistGroup/Metrolist/main/fastlane/metadata/android/en-US/images/phoneScreenshots/android-1.png" width="30%" alt="Music player screenshot 1" />
  <img src="https://raw.githubusercontent.com/MetrolistGroup/Metrolist/main/fastlane/metadata/android/en-US/images/phoneScreenshots/android-2.png" width="30%" alt="Music player screenshot 2" />
  <img src="https://raw.githubusercontent.com/MetrolistGroup/Metrolist/main/fastlane/metadata/android/en-US/images/phoneScreenshots/android-3.png" width="30%" alt="Music player screenshot 3" />
</p>
<p align="center"><em>Player screenshots from the upstream <a href="https://github.com/MetrolistGroup/Metrolist">Metrolist</a> project.</em></p>

### Clip Studio
<p align="center">
  <img src="docs/screenshots/clip-studio-1.jpg" width="30%" alt="Clip Studio themes view" />
  <img src="docs/screenshots/clip-studio-2.jpg" width="30%" alt="Clip Studio video render settings" />
</p>

## Features

### Music player
- YouTube Music streaming and search
- Library and playlists
- Synced lyrics
- Background playback
- Downloads for offline listening
- Material 3 interface with themes

### Clip Studio
- Trim the exact part of a song with word-level lyric timing
- 142 lyric-video themes with mood filters
- Customize fonts, colors, animation, and layout
- Editable title/artist details and channel branding
- Thumbnail generator with 26 styles
- Render MP4 in 720p/1080p at 24/30/60 fps
- Aspect ratios 1:1, 4:5, 9:16, and 16:9 for Shorts, Reels, and YouTube
- Save to the gallery or share directly

## Download

Get the latest APKs from the [Releases page](https://github.com/Miuthjuf53/TuneCut/releases/latest):

| APK | Description |
| --- | --- |
| `TuneCut.apk` | Universal — works on every phone, recommended if unsure |
| `TuneCut-arm64-v8a.apk` | Most modern phones, smaller download |
| `TuneCut-armeabi-v7a.apk` | Older 32-bit phones |
| `TuneCut-x86_64.apk` | Emulators and Chromebooks |

Updates install directly over the previous version, and the app checks this repository for new releases.

## Build from source

Requirements: **JDK 21** and **Android Studio**.

```bash
git clone https://github.com/Miuthjuf53/TuneCut.git
cd TuneCut
./gradlew :app:assembleDebug
```

Release builds are signed in GitHub Actions using repository secrets. Do not commit any keystore or password to the repository.

## Credits

TuneCut is built and owned by **Junayed Islam Shanto** (Bangladesh). It is based on [Metrolist](https://github.com/MetrolistGroup/Metrolist) — thank you to **Mo Agamy** (lead developer), **Adriel O'Connel**, **Nyx**, and all Metrolist contributors. Clip Studio is TuneCut's own addition.

## License

TuneCut is licensed under the **GNU General Public License v3.0 (GPL-3.0)**. See the [LICENSE](LICENSE) file for the full text.

## Disclaimer

TuneCut is not affiliated with, funded, authorized, or endorsed by YouTube, Google LLC, or their affiliates. YouTube Music availability depends on region.

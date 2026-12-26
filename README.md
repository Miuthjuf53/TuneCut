<div align="center">

<img src="app/src/main/res/drawable-nodpi/tunecut_logo.png" alt="TuneCut logo" width="140" />

# TuneCut

### Hear it. Clip it. Own the moment.

**A beautiful YouTube Music player with a complete lyric-video creator studio built in.**

Listen to a song, tap one button, pick the best part, choose a theme —
and render a finished lyric video, ready to upload. No second app. No desktop editor.
No downloading the song, hunting for lyrics, and syncing them by hand.

[![Latest release](https://img.shields.io/github/v/release/Miuthjuf53/TuneCut?style=for-the-badge&color=0e7490)](https://github.com/Miuthjuf53/TuneCut/releases/latest)
[![Downloads](https://img.shields.io/github/downloads/Miuthjuf53/TuneCut/total?style=for-the-badge&color=65a30d)](https://github.com/Miuthjuf53/TuneCut/releases)
[![License: GPL-3.0](https://img.shields.io/badge/License-GPL--3.0-blue?style=for-the-badge)](LICENSE)
[![Android 8.0+](https://img.shields.io/badge/Android-8.0%2B-3ddc84?style=for-the-badge&logo=android&logoColor=white)](#download)

[Download](#download) · [Why TuneCut?](#why-tunecut-exists) · [The Player](#part-1--the-music-player) · [Clip Studio](#part-2--clip-studio) · [How to Use](#how-to-use-tunecut) · [Credits](#credits)

</div>

---

## TuneCut at a glance

| | |
|---|---|
| 🎧 **What it is** | A full-featured YouTube Music player for Android |
| ✂️ **What makes it different** | **Clip Studio** — a lyric-video maker living inside the player |
| 🎨 **Themes** | **142** frame styles across 6 moods |
| 🖼️ **Thumbnails** | **26** ready-made thumbnail styles |
| 📐 **Formats** | 9:16 · 16:9 · 1:1 · 4:5 — Shorts, Reels, TikTok, YouTube, posts |
| 🎬 **Export** | MP4 up to 1080p · 24 / 30 / 60 fps · up to Studio bitrate |
| 📱 **Platform** | Android 8.0 (API 26) and above |
| 💸 **Price** | Free and open source (GPL-3.0) |

```mermaid
flowchart LR
    A["🎵 Play a song"] --> B["✂️ Tap the Clip button"]
    B --> C["⏱️ Pick the best part"]
    C --> D["🎨 Choose a theme"]
    D --> E["🎬 Render"]
    E --> F["🚀 Upload anywhere"]
```

---

## Why TuneCut exists

Making one lyric short the normal way is a small project of its own:

1. Download the song from somewhere.
2. Find the lyrics — the *correct* lyrics, with timing.
3. Open a video editor and sync every line by hand.
4. Design a background, place the cover, style the text.
5. Export, then finally upload.

Five steps, several apps, and most of the time is spent on plumbing instead of the
creative part. Yet everything you need is already inside your music player: the song,
the cover art, the artist, and the synced lyrics.

**That is the idea behind TuneCut.** The player already has the song and the lyrics —
so the studio should live inside the player. When a line hits you while listening,
you tap the scissors button, and thirty seconds later you are choosing a theme for
your clip instead of fighting an editor.

TuneCut is built and owned by **Junayed Islam Shanto (Bangladesh)** on top of the
excellent open-source player **[Metrolist](https://github.com/MetrolistGroup/Metrolist)**,
with Clip Studio added as TuneCut's own creator section. The player foundation is
Metrolist's work and is credited as such everywhere; the studio, the identity, and
this project are TuneCut's.

### TuneCut vs. Metrolist — honestly

| | Metrolist | TuneCut |
|---|---|---|
| YouTube Music playback | ✅ | ✅ (same foundation) |
| Library, playlists, downloads, lyrics | ✅ | ✅ |
| Equalizer, sleep timer, widgets, Android Auto | ✅ | ✅ |
| **Lyric-video maker inside the player** | ❌ | ✅ **Clip Studio** |
| **142 clip themes + 26 thumbnail styles** | ❌ | ✅ |
| **Render & share clips without another app** | ❌ | ✅ |
| App identity, logo, About screen | Metrolist | TuneCut (owner-credited) |
| Update channel | Metrolist releases | TuneCut's own releases |

If you only want to listen, either app serves you well. If you also **create** —
lyric shorts, status videos, fan edits, channel uploads — TuneCut removes the
entire download-edit-sync workflow from your life.

---

## Screenshots

<div align="center">

<img src="https://raw.githubusercontent.com/MetrolistGroup/Metrolist/main/fastlane/metadata/android/en-US/images/phoneScreenshots/android-1.png" width="240" alt="Player" />
<img src="https://raw.githubusercontent.com/MetrolistGroup/Metrolist/main/fastlane/metadata/android/en-US/images/phoneScreenshots/android-2.png" width="240" alt="Library" />
<img src="https://raw.githubusercontent.com/MetrolistGroup/Metrolist/main/fastlane/metadata/android/en-US/images/phoneScreenshots/android-3.png" width="240" alt="Lyrics" />

*The player foundation, courtesy of the Metrolist project.*

<img src="docs/screenshots/clip-studio-1.jpg" width="240" alt="Clip Studio themes" />
<img src="docs/screenshots/clip-studio-2.jpg" width="240" alt="Clip Studio timing" />

*Clip Studio — TuneCut's own creator section.*

</div>

---

## Part 1 — The music player

TuneCut is first a serious music player. The foundation comes from Metrolist, one of
the most complete open-source YouTube Music clients on Android, so everyday listening
is fast, familiar, and deep.

### Listening

- **Full YouTube Music catalogue** — search songs, albums, artists, playlists and videos
- **Background playback** with a proper media session, notification controls and lock-screen support
- **Offline downloads** — save songs and whole playlists for listening without a connection
- **Your library, your way** — liked songs, albums, artists, playlists, history and most-played stats
- **Account sign-in** to bring your own YouTube Music library and playlists with you
- **Queue control** — add to queue, radio/autoplay, shuffle, repeat, reorder
- **Audio polish** — crossfade and gapless playback, skip-silence, playback speed and pitch
- **Built-in equalizer** with presets and per-band control

### Lyrics

- **Synced lyrics** that follow the song line by line
- **Multiple lyrics providers** with priority you control
- **Animation styles** — karaoke fill, glow, fade, slide, Apple-style and more
- **Romanization** for scripts you can't read yet, plus optional AI translation
- Adjustable text size, position, line spacing and timing offset

### Everyday extras

- **Sleep timer** — including daily schedules and gentle fade-out
- **Home-screen widgets**, including a turntable-style widget and a music-recognition widget
- **Music recognition** — identify a song playing around you
- **Android Auto** support for the car
- **Last.fm scrobbling** and **Discord Rich Presence** integrations
- **Listen Together** sessions, wake-up **alarm playlists**, backup & restore
- **Deep appearance settings** — dark theme, colour palettes, fonts and layout options
- **In-app updates** from TuneCut's own GitHub releases

---

## Part 2 — Clip Studio

Clip Studio is TuneCut's own section, and the reason this app exists. It turns the
song you are listening to into a finished lyric video **without leaving the player**.

### The studio in numbers

| Ingredient | Count |
|---|---:|
| Frame styles / themes | **142** |
| Mood filters (Romantic · Sad · Chill · Hype · Retro · Wild) | 6 |
| Fonts | 13 |
| Lyric animations (word highlight, karaoke fill, typewriter, bounce, slide, fade-glow, glitch, static) | 8 |
| Layouts | 5 |
| Background styles | 4 |
| Audio-reactive visualizer patterns | 9 |
| Thumbnail styles | **26** |
| Aspect ratios | 4 (9:16, 16:9, 1:1, 4:5) |
| Resolutions | 720p · 1080p |
| Frame rates | 24 · 30 · 60 fps |
| Bitrate tiers | Balanced · High · Studio |

Every theme is its own little world — its own colours, font, layout, cover placement,
lyric position and motion — not the same template recoloured. A polaroid pinned to a
wall, an airport departure board, a retro game screen, a neon sign: the lyric line
belongs to the scene.

### What Clip Studio can do

- **Start from the song itself** — cover, title, artist and synced lyrics come along automatically
- **Precise timing** — trim the exact range, scrub the playhead, tap any lyric line to jump the start there, set a maximum duration, or use the full song
- **Word-level lyric timing** — highlight follows the singing, word by word
- **Two creation modes** — full Lyrics Video, or Visualizer Only
- **Audio-reactive visuals** — visualizers and glow move with the music
- **Customize everything** — colours, font, animation, layout, text size and alignment, header/footer badges
- **Details & branding** — edit title/artist/album, add your channel name, handle, platform and logo (saved for next time)
- **Auto-generated upload text** — ready-made YouTube title and description, plus a copy-all summary
- **Thumbnail maker** — 26 styles with palette and lighting options, save or share instantly
- **Real rendering on-device** — hardware-encoded MP4 (MediaCodec), saved to your Movies folder and shareable to any app
- **Live preview** while you edit, with a fullscreen preview before you commit

---

## How to use TuneCut

### Just listening

1. Open TuneCut and search for a song, album or artist — or browse your library.
2. Tap to play. Use the queue, lyrics view, equalizer and sleep timer from the player.
3. Download anything you want available offline.

### Making a lyric clip (the 1-minute workflow)

1. **Play the song** you want to clip.
2. Tap the **✂️ Clip button** in the player. Clip Studio opens with that song loaded.
3. **Timing tab** — drag the range to the best part (the hook, the drop, the line
   everyone will replay). Tap a lyric line to snap the start exactly to it.
4. **Themes tab** — filter by mood and pick a world for your clip. Preview updates live.
5. **Customize tab** — adjust font, animation, layout, colours and text until it feels right.
6. **Details tab** — check the title/artist, grab the auto-generated upload title and description.
7. **Brand tab** — add your channel name, handle and logo once; they are remembered.
8. **Render tab** — choose format (9:16 for Shorts/Reels/TikTok, 16:9 for YouTube),
   resolution and quality, then render.
9. The finished MP4 lands in your **Movies** folder — share it straight to YouTube,
   Facebook or Instagram. Make a matching thumbnail in the studio before you upload.

> **Tip:** For Shorts and Reels, 9:16 at 1080p/30fps is the sweet spot. For a full
> YouTube lyric video, switch to 16:9 and full-song mode.

---

## Download

Get the latest version from **[GitHub Releases](https://github.com/Miuthjuf53/TuneCut/releases/latest)**:

| File | Who should download it |
|---|---|
| **`TuneCut.apk`** | **Universal — works on every phone. Choose this if unsure.** |
| `TuneCut-arm64-v8a.apk` | Most modern phones (smaller download) |
| `TuneCut-armeabi-v7a.apk` | Older 32-bit phones |
| `TuneCut-x86_64.apk` | Emulators and Chromebooks |
| `SHA256SUMS.txt` | Checksums to verify your download |

**Installing:** download the APK, open it, and allow installation if Android asks.
Updates install over the old version — your library and settings stay. After the
first install, TuneCut can check for its own updates from inside the app.

**Requirements:** Android 8.0 or above, and an internet connection for streaming
(YouTube Music availability varies by region).

---

## Frequently asked questions

<details>
<summary><b>Is TuneCut free?</b></summary>

Yes — completely free and open source under the GPL-3.0 license. No account with
TuneCut, no subscription, no locked studio features.
</details>

<details>
<summary><b>Do I need a YouTube Premium subscription?</b></summary>

No. TuneCut works without one. Signing in with your Google account is optional and
only serves to sync your own library and playlists.
</details>

<details>
<summary><b>How is this different from Metrolist?</b></summary>

TuneCut is built on Metrolist's player foundation — credited openly — and adds
Clip Studio, its own identity and its own release channel. Metrolist is a player;
TuneCut is a player that also creates.
</details>

<details>
<summary><b>Where do my rendered clips go?</b></summary>

To your phone's Movies folder as standard MP4 files. From there you can upload or
share them anywhere — YouTube, Facebook, Instagram, TikTok, WhatsApp.
</details>

<details>
<summary><b>Can I use clips commercially?</b></summary>

TuneCut the app is GPL-3.0, but the songs and lyrics belong to their respective
rights holders. Whether a clip can be monetized depends on the platform's rules and
the song's licensing — that part is between you and the rights holders.
</details>

<details>
<summary><b>Why isn't TuneCut on the Play Store?</b></summary>

TuneCut is distributed directly through GitHub Releases, like many open-source
YouTube Music clients. Downloading the APK above is the official way to get it.
</details>

---

## Build from source

You need **JDK 21** and the Android SDK.

```bash
git clone https://github.com/Miuthjuf53/TuneCut.git
cd TuneCut
./gradlew :app:assembleDebug
```

Release builds are produced by GitHub Actions: pushing a version tag (for example
`v1.0.0`) builds the signed universal and per-architecture APKs, generates
checksums, and publishes them to GitHub Releases automatically. Signing keys are
kept in CI secrets — never commit a keystore or password to the repository.

**Tech stack:** Kotlin · Jetpack Compose (Material 3) · Media3/ExoPlayer ·
Room · Coil · InnerTune/InnerTubex · MediaCodec rendering for Clip Studio.

---

## Credits

**TuneCut** is built and owned by **[Junayed Islam Shanto](https://github.com/Miuthjuf53)**
(Bangladesh) — the Clip Studio creator section, the TuneCut identity and this
project are his.

TuneCut stands on the shoulders of **[Metrolist](https://github.com/MetrolistGroup/Metrolist)**,
the open-source YouTube Music client that provides the player foundation. Thank you
to the Metrolist team:

- **Mo Agamy** — lead developer of Metrolist
- **Adriel O'Connel** — collaborator
- **Nyx** — collaborator

Player screenshots above are from the Metrolist project. If you enjoy the player
foundation, consider starring Metrolist too.

---

## License & disclaimer

TuneCut is free software licensed under the **[GNU General Public License v3.0](LICENSE)**.
You may use, study, share and modify it under the terms of that license; derivative
works must remain open under the same license, with credit preserved.

TuneCut is an independent, unofficial project. It is **not affiliated with,
endorsed by, or connected to YouTube, Google, or the Metrolist project**.
YouTube and YouTube Music are trademarks of Google LLC. Music and lyrics remain
the property of their respective owners, and availability of content varies by region.

---

<div align="center">

<img src="app/src/main/res/drawable-nodpi/tunecut_logo.png" alt="TuneCut" width="64" />

**TuneCut** — hear it, clip it, own the moment.

Built with ❤️ in Bangladesh by Junayed Islam Shanto · Based on Metrolist · GPL-3.0

</div>

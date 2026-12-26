# TuneCut — Project Rules

TuneCut is a music player with a built-in Clip Studio for rendering lyric videos.
Built and owned by Junayed Islam Shanto (Bangladesh).
Based on Metrolist (https://github.com/MetrolistGroup/Metrolist), licensed under GPL-3.0. Metrolist credit must never be removed.

## Protected — never change or remove in any update
- App name: TuneCut
- Logo: the songbird logo (dark charcoal background #24242F)
- Update address: this repository, Miuthjuf53/TuneCut
- The whole Clip Studio package: app/src/main/kotlin/com/metrolist/music/clip/
- The Clip button in the player and the "clip" navigation route
- About-screen credits: owner credit and "Based on Metrolist" credit
- README.md and LICENSE

## Internal names stay
Package name, namespace, applicationId, class names and rootProject.name are internal and must not be renamed. Only user-visible branding changes.

## How upstream Metrolist updates are handled
- Updates are brought in by Git merge on a separate branch, never directly on main.
- Protected items above are kept during every merge.
- A test build must run on a real phone before any release.
- versionName is TuneCut's own version (starting at 1.0.0). versionCode must always increase and must never be reset, so users can install updates over the old version.

## Clip Studio protection means no accidental changes
The Clip Studio package is protected against accidental changes during other work (rebrands, upstream merges, unrelated fixes). Intentional Clip Studio improvement is allowed and expected when a task explicitly asks for it: new themes, theme updates, optimization, and bug fixes. Such a task must state its scope clearly and must not break the Clip button, the "clip" route, or player integration.

## Release process
- Releases are published by the "Release TuneCut" GitHub Actions workflow when a version tag (for example v1.0.0) is pushed. A manual workflow run only builds test APKs and publishes nothing.
- The tag must match versionName in app/build.gradle.kts, or the workflow fails on purpose.
- Release assets are always named TuneCut.apk (universal), TuneCut-arm64-v8a.apk, TuneCut-armeabi-v7a.apk, and TuneCut-x86_64.apk, plus SHA256SUMS.txt. The in-app updater recognizes these names; do not rename them.
- versionCode must increase with every release and must never be reset.

# Contributing to TuneCut

Thank you for your interest in TuneCut — a YouTube Music player with a lyric-video
creator studio (Clip Studio) built in, based on
[Metrolist](https://github.com/MetrolistGroup/Metrolist).

## Ways to help

- **Report bugs** — use the bug report template. Include your TuneCut version,
  Android version, device, and exact steps to reproduce.
- **Suggest features** — especially Clip Studio themes, layouts and export ideas.
  Describe the use case, not just the feature.
- **Improve documentation** — README fixes and clarifications are welcome.
- **Code** — see below.

## Before you code

- TuneCut's own section is **Clip Studio**. The player foundation comes from
  Metrolist; player bugs that also exist in Metrolist are usually best reported
  (and fixed) upstream first.
- Please open an issue before large changes so we can agree on the approach.
- Keep the Metrolist credit and GPL-3.0 license intact in all contributions.

## Building

Requirements: JDK 21 and the Android SDK.

```bash
git clone https://github.com/Miuthjuf53/TuneCut.git
cd TuneCut
./gradlew :app:assembleDebug
```

Release builds are signed in GitHub Actions from repository secrets. Never commit
a keystore, password, or API key.

## Pull requests

- One topic per pull request, with a clear title and description.
- Describe how you tested the change (device / Android version).
- Screenshots or a short clip help a lot for UI and Clip Studio theme changes.

## License

By contributing, you agree that your contributions are licensed under the
[GNU General Public License v3.0](LICENSE), the same license as the project.

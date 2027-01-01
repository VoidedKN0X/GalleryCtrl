# GalleryCtrl

**A private, offline gallery for your photos and videos, with an encrypted vault.**

[![Latest release](https://img.shields.io/github/v/release/VoidedKN0X/GalleryCtrl?label=download)](https://github.com/VoidedKN0X/GalleryCtrl/releases/latest) ![Android 15+](https://img.shields.io/badge/Android-15%2B-3DDC84?logo=android&logoColor=white) [![License: GPL-3.0](https://img.shields.io/badge/license-GPL--3.0-blue)](LICENSE) ![Telemetry-free](https://img.shields.io/badge/telemetry-none-brightgreen) ![Offline](https://img.shields.io/badge/internet-none-brightgreen) [![Sponsor](https://img.shields.io/badge/sponsor-GitHub-ea4aaa?logo=githubsponsors&logoColor=white)](https://github.com/sponsors/VoidedKN0X)

GalleryCtrl replaces your phone maker's gallery app. It shows the photos and videos on your phone where they already are. There's no cloud, no account and no AI service, and nothing is uploaded or scanned elsewhere. Private photos go in an encrypted vault, and what you delete is gone for good.

Part of the [Ctrl series](#the-ctrl-series) by VKNXWorks.

<a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/VoidedKN0X/GalleryCtrl"><img src=".github/assets/badge_obtainium.png" alt="Get it on Obtainium" height="80"></a>

## Screenshots

<p>
<img src=".github/assets/screenshots/1-photos.png" width="200" alt="Photos">
<img src=".github/assets/screenshots/2-viewer.png" width="200" alt="Viewer">
<img src=".github/assets/screenshots/3-albums.png" width="200" alt="Albums">
<img src=".github/assets/screenshots/4-on-this-day.png" width="200" alt="On this day">
<img src=".github/assets/screenshots/5-photos-light.png" width="200" alt="Photos light">
</p>

## Features

- **Works fully offline.** GalleryCtrl doesn't have the internet permission and never goes online
- **Photos tab:** everything newest first, grouped by day, with 2 to 6 columns
- **On this day:** photos and videos from this date in earlier years, as a row at the top of Photos and as a page of their own (Albums > On this day), grouped by year. A photo counts on the day it was taken where it was taken, using the camera's own clock, so holiday photos from another time zone land on the right day; photos from 29 February show on 28 February in other years
- **Albums tab:** every folder, plus Favourites, Videos, the Vault, Duplicates and Storage
- **Pin and hide folders:** long-press a folder to pin it to the top of Albums, or hide it from Photos, Albums, search, On this day and duplicates (Settings > Library > Hidden folders shows it again; hiding doesn't move or lock anything)
- **Fast scroll:** drag the handle on the right edge of a long grid to jump through the years, with a month-and-year bubble
- **Storage page:** how much space photos, videos, the vault, each folder and each file type take, the largest files, and the free space left on the phone
- **Viewer:** swipe between photos, pinch or double-tap to zoom (very large photos, up to 200 MP, load sharper as you zoom), and Ultra HDR photos shown in HDR on HDR screens
- **Video playback** with Android's own player controls, playback speed (0.25× to 2×) and one-frame steps back and forward
- **Animated pictures:** GIFs and animated WebP, AVIF and HEIF play in the viewer
- **Move, copy and rename** photos and videos into any folder or a new one, through Android's own confirmation (no "all files" access)
- **Info:** date, size and resolution, folder, camera, lens, exposure and the photo's location (shown on the phone only)
- **Search** by file name, folder or date ("june 2024", "12 november")
- **Select several** with a long-press: share, favourite, delete or move to the vault
- **Open with GalleryCtrl:** view a photo or video another app opens, and use GalleryCtrl as the photo picker when an app asks you to choose photos or videos (only the files you pick are handed over)
- **Share** photos and videos with any app; they are sent exactly as they are in your library
- **Edit** in [LumenCtrl](https://github.com/VoidedKN0X/LumenCtrl) if it's installed, otherwise in any editor you choose
- **Set as** wallpaper or contact photo, and **slideshows** of any album (2, 4 or 8 seconds per photo)
- **Duplicate finder:** near-identical photos (bursts, re-saved copies) found on the phone by comparing structure and colour; keep the best and delete the rest
- **Encrypted vault:** move photos and videos into GalleryCtrl's own storage, encrypted with AES-256-GCM under a key held in the phone's secure hardware; the originals are removed from your library. View, restore or delete them (videos of any size play, seek and restore); the vault can ask for your app PIN every time you open it
- **Bring in a vault export:** a password-protected copy of a vault, made with GalleryCtrl for Linux, is added to this vault with the button at the top of the vault. What was already there is skipped; nothing decrypted is written anywhere
- **Delete means deleted:** there's no trash bin, so deleted photos don't linger in a hidden folder. Android asks you to confirm each delete
- **Limited access:** allow only the photos you pick, and add more any time
- **Back up and restore settings** to a file you pick (no PIN, keys, vault or photos in it; a restore never weakens privacy settings)
- **App lock** with its own PIN and optional fingerprint unlock, and **Hide in screenshots** / **Hide in recent apps** (all off until you turn them on)
- **English, Dutch, French and German**, following your phone's language (or the language you pick for GalleryCtrl in Android's per-app language setting)
- **Ctrl Tonal look**, shared by every Ctrl app: dark and light, following your phone's dark theme setting, one accent colour per app (or your wallpaper's), your phone's own fonts; landscape, tablet and foldable layouts
- **Short vibrations** when you switch tabs, flip a switch, select photos by dragging or type your PIN; a firmer one when you hold a photo to select it and after a wrong PIN. They are Android's own touch feedback, which has its setting in Android

## Requirements

- Android 15 or newer, on a 64-bit ARM phone (nearly every phone from the last several years)
- Works on any Android ROM as a normal app: stock Android, LineageOS, GrapheneOS, CalyxOS, /e/OS and the phone makers' own systems. It doesn't need root.
- **Google-free and de-Googled:** no Google Play services, Firebase or other Google libraries, and the app never contacts Google.

## Install

1. Open the [latest release](https://github.com/VoidedKN0X/GalleryCtrl/releases/latest) on your phone, scroll down to **Assets** and tap the file that ends in `.apk` (for example `GalleryCtrl-v0.1.0.apk`). The "Source code" zip and tar.gz files are not the app; you don't need them.
2. Open it on your phone. Android may ask you to allow installing apps from your browser or file manager.
3. Updates install over the old version. Your settings and vault are kept.

**Automatic updates:** on your phone, tap the Obtainium button above. Install [Obtainium](https://github.com/ImranR98/Obtainium) first; the button adds GalleryCtrl and installs every new release for you. If the button doesn't open the app, add `https://github.com/VoidedKN0X/GalleryCtrl` in Obtainium by hand.

## Is it safe to install?

- **Open source.** All of GalleryCtrl's code is in this repo, under the GPL-3.0 licence. Anyone can read it.
- **Built by GitHub, not on a personal computer.** Every release on the Releases page is built by [the build workflow](.github/workflows/build.yml) on GitHub Actions, straight from the code in this repo. Each build also checks that the app has no network permission and no Google libraries. The signing key is kept away from the build: one job builds the APK without any secrets, and a separate job that runs no code from this repo signs it and checks the signature against the fingerprint below.
- **Always signed with the same key.** Android refuses to install an update signed with a different key over GalleryCtrl. The SHA-256 fingerprint of GalleryCtrl's signing certificate is:

  ```
  02:1A:90:9B:83:9F:67:9E:15:57:53:44:94:2E:8B:A1:2B:EA:BC:3F:B0:39:62:06:0B:02:70:8D:3A:9D:16:20
  ```

  Advanced users can check it with [AppVerifier](https://github.com/soupslurpr/AppVerifier).

**Check a download.** Every release is built and published by GitHub Actions, never on a personal computer:

- The release notes end with the APK's **SHA-256** checksum. Compare it with `sha256sum GalleryCtrl-vX.Y.Z.apk` (or `Get-FileHash` on Windows).
- Each release APK has a signed **build provenance attestation**. With the [GitHub CLI](https://cli.github.com/), `gh attestation verify GalleryCtrl-vX.Y.Z.apk -R VoidedKN0X/GalleryCtrl` proves it was built by this repo's workflow from the tagged commit.
- The signing-certificate fingerprint above stays the same for every release.

**Permissions.** GalleryCtrl has **no internet permission**: it can't go online at all. It never asks for "all files" access; changes to your library go through Android's own confirmation dialogs.

| Permission | What GalleryCtrl uses it for |
| --- | --- |
| Photos and videos (all, or only the ones you pick) | Showing your library where it is on the phone. |
| Access media location | Showing a photo's location in its Info. Never sent anywhere by GalleryCtrl. |
| Use biometric hardware | Optional fingerprint unlock for the app lock and the vault. |
| Hide other apps' floating windows over the PIN screen | While the lock or PIN screen is showing, other apps' floating windows are hidden over it. |
| App-internal broadcasts (`com.vknxworks.galleryctrl.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`) | Added by AndroidX so that only GalleryCtrl itself can send to its own internal receivers. |

See [Privacy](#privacy) for what happens to your data.

## Getting started

- **Access:** allow all photos and videos, or pick only some ("Select photos and videos"). You can choose more later from the banner on the Photos tab.
- **View:** tap a photo. Tap again to hide the bars; pinch or double-tap to zoom; the play button starts a slideshow.
- **Select:** long-press a photo, tap more, then use the bar at the bottom.
- **Vault:** select photos and tap the lock. Open it from **Albums > Vault**. Android asks you to confirm removing the originals from your library.
- **Duplicates:** **Albums > Duplicates** compares your photos on the phone; **Keep best** deletes the others in that group.
- **Settings** (profile picture): grid size, On this day, slideshow speed, hidden folders, the vault PIN, privacy, and back up and restore.

## App lock and vault

Turn the app lock on under **Settings > Privacy and security > App lock**. It's off until you turn it on.

- **Its own app PIN** of at least 6 digits, separate from your phone's screen lock. Very obvious PINs such as 111111 or 123456 are refused.
- **Unlock with fingerprint** (optional) only accepts strong biometrics, checked by the phone's secure hardware. The PIN is still needed after the phone restarts and at least every 72 hours.
- **The PIN is never stored.** It's stretched with 600,000 rounds of PBKDF2 and mixed with a key held in the phone's secure hardware.
- **Wrong PINs:** after 5 tries you wait 30 seconds, doubling up to 15 minutes. Restarting the app or the phone, or changing the clock, doesn't skip the wait.
- **The vault** asks for the PIN (or fingerprint) every time you open it when the lock is on and **Settings > Vault > Ask for the PIN for the vault** is on (the default), even though the app itself is already unlocked. It's the same PIN, fingerprint and wrong-PIN lockout as the app lock. Leaving the vault, or the app locking, closes it again.
- **How the vault is encrypted:** every file gets its own random AES-256 key, which is wrapped (encrypted) by the vault key that never leaves the phone's secure hardware, so a copy of the files is useless elsewhere. The file itself is encrypted in 64 KB pieces with AES-256-GCM, each piece checked on its own, so a changed, swapped or cut-off piece is refused. That lets videos stream straight from the encrypted file while you watch (seeking works, nothing decrypted is written anywhere) and lets restore copy any size piece by piece. Each item also has a small encrypted thumbnail, so the vault grid never decrypts the originals. The list of what's in the vault is encrypted too. Photos are decrypted in memory only.
- **Vaults from 0.6.0 and older** used one encrypted stream per file, which the phone can only decrypt whole in memory (large videos couldn't play or be restored). They are converted once, in the background, the first time the new version starts: each file is written in the new format, read back completely and compared with the original, and only then is the old file deleted. If the app is closed or the phone switches off half-way, it carries on at the next start; no file is ever deleted before its new copy has been checked. Files too large to convert stay as they are (and are tried again at the next start); until a file is converted it opens the old way (a video is decrypted into GalleryCtrl's private cache, then overwritten and deleted when you leave the vault or the app locks).
- **Forgot your PIN?** It can't be recovered. The lock screen offers to delete the vault (it's what the lock protects, and its key is deleted too), reset GalleryCtrl's settings and turn the lock off. Your photo library isn't touched. If your phone has a screen lock, you first confirm with it (PIN, pattern, password or fingerprint), so someone who picks up your unlocked phone can't reset the lock or delete your vault. Without a screen lock on the phone, the confirmation dialog is all there is.

**Hide in screenshots** and **Hide in recent apps** (both off by default): the first keeps GalleryCtrl out of screenshots and screen recordings, the second shows a blank card in the recent-apps view while screenshots still work.

## Privacy

**Telemetry-free.** GalleryCtrl has no analytics, crash reporting, usage stats or tracking of any kind. It has **no internet permission**, works fully offline and never connects to the internet. Every build checks that the app has no network permission and no Google libraries.

- Your photos are read in place. GalleryCtrl keeps no copy, index or thumbnails of its own outside Android's thumbnail store; the duplicate finder works in memory.
- **Locations stay on the phone.** GalleryCtrl reads where a photo was taken only when you open that photo's Info, shows it there, and doesn't save it or send it anywhere. There is no photo map and no scan of your library for locations. On this day reads only the dates of your photos, on the phone, and keeps them in memory only.
- No cloud sync, face recognition service, AI eraser or anything else that sends photos away.
- **Sharing sends the original file.** A photo or video you share goes to the other app exactly as it is, including the place it was taken if the file has one. GalleryCtrl no longer makes location-free copies; if a file must not carry its location, remove it before sharing or use a camera that doesn't record one.
- The vault and settings are in GalleryCtrl's private storage. Android backups don't include them, and GalleryCtrl is left out of Android's cloud backup and its phone-to-phone transfer.
- The Support, Report a bug, Source code and Licence links on the You page open in your browser, only when you tap them.

## Security

Found a security problem? Please don't open a public issue: [report it privately](https://github.com/VoidedKN0X/GalleryCtrl/security/advisories/new). [SECURITY.md](SECURITY.md) says what counts, which versions get fixes and how releases are built and protected.

## How GalleryCtrl is made

GalleryCtrl is a one-person project by VoidedKN0X (VKNXWorks). Much of the code is written with the help of AI (Claude, by Anthropic). I decide what the app does, review the changes and use the app myself. Every change is listed in the [changelog](CHANGELOG.md), and you can read every line of code here.

## Build from source

You need [Android Studio](https://developer.android.com/studio), or JDK 17 or newer and the Android SDK.

1. Clone the repo:
   ```bash
   git clone https://github.com/VoidedKN0X/GalleryCtrl.git
   cd GalleryCtrl
   ```
2. Build the app:
   ```bash
   ./gradlew assembleDebug
   ```
   On Windows, use `gradlew.bat assembleDebug`.
3. The APK is in `app/build/outputs/apk/debug/`. Copy it to your phone and install it.

**Dependency verification.** Every library and build plugin download is checked against the sha256 checksums in `gradle/verification-metadata.xml`, and the build fails on any mismatch. When you change a dependency, a plugin or the Gradle version, run the **Dependency verification metadata** workflow (Actions tab, *Run workflow*), check the diff of the file it prints and commit it in the same push.

## Support the project

GalleryCtrl is free and open source. If it's useful to you, you can support development on [GitHub Sponsors](https://github.com/sponsors/VoidedKN0X). Please report bugs and ideas with the [bug report and feature request forms](https://github.com/VoidedKN0X/GalleryCtrl/issues/new/choose). Starring the repo helps too.

## The Ctrl series

Native apps for self-hosted services and everyday tools, all with the same design. Most of them exist for Android and for Linux phones (postmarketOS / Phosh). The Android apps install from their Releases page or the [CtrlF-Droid](https://github.com/VoidedKN0X/CtrlF-Droid) F-Droid repo, the Linux apps with apk from the [Ctrl apk repository](https://github.com/VoidedKN0X/ctrl-apk).

| App | What it's for | Android | Linux |
| --- | --- | --- | --- |
| AdCtrl | Control your AdGuard Home DNS server | [AdCtrl](https://github.com/VoidedKN0X/AdCtrl) | [AdCtrl-Linux](https://github.com/VoidedKN0X/AdCtrl-Linux) |
| ArrCtrl | Radarr, Sonarr, Prowlarr, Bazarr, qBittorrent, autobrr and Cleanuparr in one app | [ArrCtrl](https://github.com/VoidedKN0X/ArrCtrl) | [ArrCtrl-Linux](https://github.com/VoidedKN0X/ArrCtrl-Linux) |
| AskCtrl | Chat with Claude, OpenAI and your own AI servers, with your own keys | [AskCtrl](https://github.com/VoidedKN0X/AskCtrl) | [AskCtrl-Linux](https://github.com/VoidedKN0X/AskCtrl-Linux) |
| AuthCtrl | Offline two-factor authenticator with an encrypted vault | [AuthCtrl](https://github.com/VoidedKN0X/AuthCtrl) | [AuthCtrl-Linux](https://github.com/VoidedKN0X/AuthCtrl-Linux) |
| BeamCtrl | TV remote for phones with an IR blaster | [BeamCtrl](https://github.com/VoidedKN0X/BeamCtrl) | – |
| BinCtrl | Waste collection calendar for Belgium, with reminders | [BinCtrl](https://github.com/VoidedKN0X/BinCtrl) | [BinCtrl-Linux](https://github.com/VoidedKN0X/BinCtrl-Linux) |
| CallCtrl | Phone app: dialer, call history and in-call screen | [CallCtrl](https://github.com/VoidedKN0X/CallCtrl) | – |
| CameraCtrl | Private camera with RAW (DNG) on every lens | [CameraCtrl](https://github.com/VoidedKN0X/CameraCtrl) | [CameraCtrl-Linux](https://github.com/VoidedKN0X/CameraCtrl-Linux) |
| ChatCtrl | Matrix chat client for matrix.org and self-hosted Synapse | [ChatCtrl](https://github.com/VoidedKN0X/ChatCtrl) | [ChatCtrl-Linux](https://github.com/VoidedKN0X/ChatCtrl-Linux) |
| ClockCtrl | Alarms, timers, stopwatch and world clock | [ClockCtrl](https://github.com/VoidedKN0X/ClockCtrl) | [ClockCtrl-Linux](https://github.com/VoidedKN0X/ClockCtrl-Linux) |
| ContactCtrl | Contacts: browse, edit, import and export | [ContactCtrl](https://github.com/VoidedKN0X/ContactCtrl) | – |
| CordCtrl | Unofficial, native Discord client | [CordCtrl](https://github.com/VoidedKN0X/CordCtrl) | [CordCtrl-Linux](https://github.com/VoidedKN0X/CordCtrl-Linux) |
| CraftyCtrl | Manage Minecraft servers on Crafty Controller | [CraftyCtrl](https://github.com/VoidedKN0X/CraftyCtrl) | [CraftyCtrl-Linux](https://github.com/VoidedKN0X/CraftyCtrl-Linux) |
| DateCtrl | Calendar for the calendars on your phone and your accounts | [DateCtrl](https://github.com/VoidedKN0X/DateCtrl) | [DateCtrl-Linux](https://github.com/VoidedKN0X/DateCtrl-Linux) |
| DiagCtrl | Offline phone tests and reports | [DiagCtrl](https://github.com/VoidedKN0X/DiagCtrl) | – |
| DocCtrl | Private, offline viewer for PDFs, e-books and comics | [DocCtrl](https://github.com/VoidedKN0X/DocCtrl) | [DocCtrl-Linux](https://github.com/VoidedKN0X/DocCtrl-Linux) |
| FilesCtrl | File manager with NFS, SMB, SFTP, FTP and WebDAV | [FilesCtrl](https://github.com/VoidedKN0X/FilesCtrl) | [FilesCtrl-Linux](https://github.com/VoidedKN0X/FilesCtrl-Linux) |
| FluxCtrl | Native Fluxer chat client with voice and video calls | [FluxCtrl](https://github.com/VoidedKN0X/FluxCtrl) | [FluxCtrl-Linux](https://github.com/VoidedKN0X/FluxCtrl-Linux) |
| FrigateCtrl | Watch and review your Frigate NVR cameras | [FrigateCtrl](https://github.com/VoidedKN0X/FrigateCtrl) | [FrigateCtrl-Linux](https://github.com/VoidedKN0X/FrigateCtrl-Linux) |
| **GalleryCtrl** (this app) | Private, offline gallery with an encrypted vault | [GalleryCtrl](https://github.com/VoidedKN0X/GalleryCtrl) | [GalleryCtrl-Linux](https://github.com/VoidedKN0X/GalleryCtrl-Linux) |
| HomeCtrl | Native app for your Home Assistant | [HomeCtrl](https://github.com/VoidedKN0X/HomeCtrl) | [HomeCtrl-Linux](https://github.com/VoidedKN0X/HomeCtrl-Linux) |
| ImmichCtrl | Photos and backup for your Immich server | [ImmichCtrl](https://github.com/VoidedKN0X/ImmichCtrl) | [ImmichCtrl-Linux](https://github.com/VoidedKN0X/ImmichCtrl-Linux) |
| JellyCtrl | Movies, shows, music and Live TV from Jellyfin | [JellyCtrl](https://github.com/VoidedKN0X/JellyCtrl) | [JellyCtrl-Linux](https://github.com/VoidedKN0X/JellyCtrl-Linux) |
| LijnCtrl | Live De Lijn bus and tram departures | [LijnCtrl](https://github.com/VoidedKN0X/LijnCtrl) | [LijnCtrl-Linux](https://github.com/VoidedKN0X/LijnCtrl-Linux) |
| LinkCtrl | Connect your phone and computer (KDE Connect) | [LinkCtrl](https://github.com/VoidedKN0X/LinkCtrl) | [LinkCtrl-Linux](https://github.com/VoidedKN0X/LinkCtrl-Linux) |
| LumenCtrl | Private, offline photo and video editor | [LumenCtrl](https://github.com/VoidedKN0X/LumenCtrl) | [LumenCtrl-Linux](https://github.com/VoidedKN0X/LumenCtrl-Linux) |
| MailCtrl | Email for Gmail and Proton Mail | [MailCtrl](https://github.com/VoidedKN0X/MailCtrl) | [MailCtrl-Linux](https://github.com/VoidedKN0X/MailCtrl-Linux) |
| MapsCtrl | Private, offline maps and navigation | [MapsCtrl](https://github.com/VoidedKN0X/MapsCtrl) | [MapsCtrl-Linux](https://github.com/VoidedKN0X/MapsCtrl-Linux) |
| MemoCtrl | Notes on your Memos server | [MemoCtrl](https://github.com/VoidedKN0X/MemoCtrl) | [MemoCtrl-Linux](https://github.com/VoidedKN0X/MemoCtrl-Linux) |
| NaviCtrl | Music player for Navidrome servers | [NaviCtrl](https://github.com/VoidedKN0X/NaviCtrl) | [NaviCtrl-Linux](https://github.com/VoidedKN0X/NaviCtrl-Linux) |
| NtfyCtrl | Shared ntfy push service for the Ctrl apps, with topics and history | – | [NtfyCtrl-Linux](https://github.com/VoidedKN0X/NtfyCtrl-Linux) |
| PaperCtrl | Scan and browse documents on Paperless-ngx | [PaperCtrl](https://github.com/VoidedKN0X/PaperCtrl) | [PaperCtrl-Linux](https://github.com/VoidedKN0X/PaperCtrl-Linux) |
| PrintCtrl | Bambu Lab printers through Bambuddy, and Spoolman spools | [PrintCtrl](https://github.com/VoidedKN0X/PrintCtrl) | [PrintCtrl-Linux](https://github.com/VoidedKN0X/PrintCtrl-Linux) |
| ProxCtrl | Manage your Proxmox VE server | [ProxCtrl](https://github.com/VoidedKN0X/ProxCtrl) | [ProxCtrl-Linux](https://github.com/VoidedKN0X/ProxCtrl-Linux) |
| RecorderCtrl | Private, offline voice recorder | [RecorderCtrl](https://github.com/VoidedKN0X/RecorderCtrl) | [RecorderCtrl-Linux](https://github.com/VoidedKN0X/RecorderCtrl-Linux) |
| ReelCtrl | Video and music player for the files on your phone and network streams | [ReelCtrl](https://github.com/VoidedKN0X/ReelCtrl) | [ReelCtrl-Linux](https://github.com/VoidedKN0X/ReelCtrl-Linux) |
| RideCtrl | Offline maintenance, fuel and mod log for your vehicles | [RideCtrl](https://github.com/VoidedKN0X/RideCtrl) | [RideCtrl-Linux](https://github.com/VoidedKN0X/RideCtrl-Linux) |
| SeerrCtrl | Request movies and shows on Seerr / Jellyseerr | [SeerrCtrl](https://github.com/VoidedKN0X/SeerrCtrl) | [SeerrCtrl-Linux](https://github.com/VoidedKN0X/SeerrCtrl-Linux) |
| SendCtrl | Send files and text to nearby devices with LocalSend | [SendCtrl](https://github.com/VoidedKN0X/SendCtrl) | [SendCtrl-Linux](https://github.com/VoidedKN0X/SendCtrl-Linux) |
| ShutterCtrl | Remote control and photo transfer for Canon cameras | [ShutterCtrl](https://github.com/VoidedKN0X/ShutterCtrl) | – |
| SkyCtrl | Weather, air quality, pollen and warnings for your places | [SkyCtrl](https://github.com/VoidedKN0X/SkyCtrl) | [SkyCtrl-Linux](https://github.com/VoidedKN0X/SkyCtrl-Linux) |
| SoundCtrl | JBL headphones and speakers, without the account | [SoundCtrl](https://github.com/VoidedKN0X/SoundCtrl) | – |
| SumCtrl | Offline calculator, unit converter and work tools | [SumCtrl](https://github.com/VoidedKN0X/SumCtrl) | [SumCtrl-Linux](https://github.com/VoidedKN0X/SumCtrl-Linux) |
| SynapseCtrl | Administer your Matrix Synapse server | [SynapseCtrl](https://github.com/VoidedKN0X/SynapseCtrl) | [SynapseCtrl-Linux](https://github.com/VoidedKN0X/SynapseCtrl-Linux) |
| TalkCtrl | Cardo intercom settings, radio and updates | [TalkCtrl](https://github.com/VoidedKN0X/TalkCtrl) | – |
| TapoCtrl | Tapo plugs, bulbs and cameras on your home network | [TapoCtrl](https://github.com/VoidedKN0X/TapoCtrl) | [TapoCtrl-Linux](https://github.com/VoidedKN0X/TapoCtrl-Linux) |
| TextCtrl | Private SMS and MMS messaging | [TextCtrl](https://github.com/VoidedKN0X/TextCtrl) | – |
| TrueCtrl | Monitor and manage your TrueNAS server | [TrueCtrl](https://github.com/VoidedKN0X/TrueCtrl) | [TrueCtrl-Linux](https://github.com/VoidedKN0X/TrueCtrl-Linux) |
| TubeCtrl | YouTube without ads, with SponsorBlock, Return YouTube Dislike and DeArrow | [TubeCtrl](https://github.com/VoidedKN0X/TubeCtrl) | [TubeCtrl-Linux](https://github.com/VoidedKN0X/TubeCtrl-Linux) |
| VaultCtrl | Bitwarden and Vaultwarden password manager | [VaultCtrl](https://github.com/VoidedKN0X/VaultCtrl) | [VaultCtrl-Linux](https://github.com/VoidedKN0X/VaultCtrl-Linux) |
| WakeCtrl | Keep the screen awake, per app or while charging | [WakeCtrl](https://github.com/VoidedKN0X/WakeCtrl) | – |
| WrtCtrl | Manage your OpenWrt router | [WrtCtrl](https://github.com/VoidedKN0X/WrtCtrl) | [WrtCtrl-Linux](https://github.com/VoidedKN0X/WrtCtrl-Linux) |

## License

GalleryCtrl is licensed under the [GNU General Public License v3.0](LICENSE). © VKNXWorks

Fonts: none bundled; the app uses your phone's own fonts.

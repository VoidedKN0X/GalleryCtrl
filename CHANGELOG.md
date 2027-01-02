# Changelog

What changed in each GalleryCtrl release. Every release on the [Releases page](https://github.com/VoidedKN0X/GalleryCtrl/releases) also lists the exact changes in that build.

To publish a new version: bump `versionCode` and `versionName` in `app/build.gradle.kts`, add a section here, and push to `main`. Pushes without a version bump only build; they don't make a release.

## v0.16.7 (2027-01-01)

Checked before this release was published, without any pictures in the app, with builds that can't use the network and are shrunk like the released one, and without a crash. **On a Samsung Galaxy S9:** updated from 0.16.6 with the app lock on, where a wrong PIN was refused and the right one opened the app. Also there: the list "Slideshow speed", in six text sizes on its side and in three upright: opened, an entry tapped, scrolled to its last line and closed with Back. Not tried: real pictures and a real fingerprint.

### Fixed
- **A panel that fills almost the whole screen reacts to taps.** In two of the Ctrl apps, such a panel took no tap and didn't close with Back, with the phone on its side or with large text. GalleryCtrl has the same kind of panel; a narrow strip above it stays free now.

## v0.16.6 (2026-12-31)

Checked before this release was published, with made-up pictures, with builds shrunk like the released one that can't use the internet, and without a crash of GalleryCtrl. **On a Samsung Galaxy S9,** without access to the phone's photos: updated from 0.16.5 with the app lock on, where the PIN was kept; the app lock turned off and on again, each with a restart; the first page with the largest text upright and on its side, and with the normal text on its side. **On an Android emulator:** the fields for searching, renaming, a new folder and the password of a vault file, each with the keyboard open, in English upright and on its side, and in German with the largest text on its side; the text typed was in sight, except in the password field, whose page can't be photographed: there its place on the page was read. A photo opened from Search and Back, and a photo with a name of 110 characters renamed, in 0.16.5 and in this version. A photo copied to a new folder, the same byte for byte. Eight settings changed and still there after a restart; the settings saved to a file and read into an emptied GalleryCtrl. The question for a vault file and its answer, with a file that isn't one, in English and German with large text, and in German with the largest text on its side. **Not tried:** bringing in a real vault file, videos, and a real finger.

### Fixed
- **With the phone on its side there is more room for what you type** when you search, make a folder, rename a photo or bring in a vault file: the title makes way while the keyboard is open, so that with the largest text the field isn't half behind the keyboard any more. The buttons follow the text and are reached by scrolling.
- After opening a photo from Search, Back returns to what you searched for. The field was empty before.
- A photo's name can have 120 characters when you rename it. Above 80, "Rename" stayed grey without a reason, also for a photo that already had such a name.

## v0.16.5 (2026-12-30)

Checked before this release was published, with test copies that can't use the internet and made-up pictures, and without a crash of GalleryCtrl. **On a Samsung Galaxy S9,** with copies shrunk like the released one and without access to the phone's photos: updated from 0.16.4 with the app lock on, where the PIN was kept; the app lock turned off and on again, each with a restart; the page that asks for access to photos at the largest text upright, and on its side at the largest and at the normal text. **On an Android emulator:** a picture put into the vault with 0.16.4 opened after the update and came back out of the vault byte for byte the same; and, with copies that measure every page, German and French at the largest text upright, German on its side at the largest and at the normal text, with the menus, lists and questions open. **Not tried:** a video, and a real finger.

### Fixed
- **With large text or the phone on its side, menus and lists at the bottom of the screen scroll to their last row,** such as a photo's menu, its details, an album's menu and the hidden folders.
- With large text, names of albums, settings and buttons get more lines instead of ending in dots.
- With the phone on its side, or with large text, a question uses more of the screen and scrolls as a whole, so that a long one can be read to its end. Buttons that don't fit beside each other stand under each other.
- The bars at the top and bottom of the screen keep readable icons while a list or menu is open.

## v0.16.4 (2026-12-27)

Checked before this release was published. On a Samsung Galaxy S9 with a build like the released one: updated from 0.16.3 with the app lock on, where the PIN and the settings were kept and a wrong PIN was refused; a photo in the vault that still opened after the update and after the lock was turned off and on again, and a photo restored to the library, byte for byte the same; Back pressed twice while a new PIN was being saved; the lock turned off, and on again after a restart; the PIN page on its side in German at the largest text, also turned in the middle of a PIN; the settings saved to a file and taken back. On the same phone with a test build: "Forgot PIN?" and "Empty the vault" with something in the vault that couldn't be deleted, and again once it could; settings saved without access to the photos, which then has no folder names in it. On an Android emulator with a test build: settings saved after Android had ended GalleryCtrl behind its file page, with the names of a hidden and a pinned folder; settings that can't be read, where no file was written and an earlier one stayed as it was; damaged settings with "Try again" and "Start over"; a damaged lock file, where the PIN still worked, and its copy damaged as well, where GalleryCtrl stayed locked; a setting that couldn't be saved; a pretended fingerprint in Android's own prompt, where the switch asked for the PIN first; and "Forgot PIN?" with a real screen lock, which changed nothing until the screen lock was given.

**Not tried:** a real finger, "Forgot PIN?" on a phone with a screen lock, and a phone with full storage.

### Changed
- **Turning on fingerprint unlock asks for your PIN first.** That way nobody can add their own finger while the app happens to be open. If it is on already, nothing changes.

### Fixed
- "Forgot PIN?" and "Empty the vault" say so when not every file in the vault could be deleted, and the lock stays on until they are. Nobody can open what is left; its key is gone.
- A settings file made after Android ended GalleryCtrl while you chose the place has your own settings in it, not the standard ones, and the names of the folders you hid or pinned.
- A setting that can't be saved, for example because the phone's storage is full, says so. Before, the switch only jumped back.
- Turning the lock off is refused when the app locks at that same moment.
- Back and Cancel no longer leave a PIN page while your PIN is being checked or saved. The page says "Saving…" meanwhile.
- The PIN keys no longer move when a longer message comes or goes.
- After a wrong PIN, some of the keys you had pressed lost their background.
- When your settings can't be read, saving them to a file leaves no empty file behind.
- In Settings, the icons beside the switches stand on the same tile as the other icons.

## v0.16.3 (2026-12-25)

Checked before this release was published, on a Samsung Galaxy S9 with made-up photos. A build like the released one, updated from 0.16.2 with the app lock on and a photo in the vault: the PIN was kept, also at a second start, a wrong PIN was refused, and the vault still showed its photo. A test build with a made-up confirmation instead of the phone's screen lock: the lock turned on, off and on again, and the PIN changed; the app stopped while a PIN was being saved, and the lock then set again; a damaged lock file, where the PIN still worked, and both copies damaged, where the app stayed locked; damaged settings with a hidden folder, where no photo was shown until the settings could be read again, and starting over; and "Forgot PIN?" with a photo in the vault, which was gone afterwards while the photo library stayed. Not tried: turning the lock off or adding to the vault while nothing can be saved, "Show all photos", and the fingerprint with this version.

### Fixed
- **Damaged settings no longer count as none.** When the file with your settings couldn't be read, GalleryCtrl started with the standard settings without a word, and the next change replaced your own. Now it says so, changes nothing, and lets you try again or start over. Until then "Hide in screenshots" and "Hide in recent apps" count as on, and no photos are shown until you choose "Show all photos", because the app can't know which folders you had hidden. A file that is only unreadable for a moment is tried again by itself.
- When adding photos to the vault fails because its list can't be saved, no second copy stays in the vault. A copy is only removed after the original was read again and has the same content.
- "Forgot PIN?" says so when the settings can't be deleted, and the lock stays on until they are.
- Restoring a settings file no longer says it worked when nothing could be saved, and no settings file is written while the settings can't be read.

### Security
- **The app lock only goes off once that is saved.** On a phone with full storage, turning it off could delete its keys although "off" wasn't saved, and at the next start no PIN opened the lock any more. Now the lock stays on, your PIN keeps working, and GalleryCtrl says so.
- **A damaged lock file no longer opens the app.** Android reads such a file as an empty one, so GalleryCtrl took it for "no app lock". The lock is now saved in two places with a checksum. If one is damaged, the other counts and your PIN keeps working. If both are, the app stays locked.

## v0.16.2 (2026-12-25)

Checked before this release was published, on a Samsung Galaxy S9 with made-up photos. A build like the released one, updated from 0.16.1 with the app lock on: the PIN was kept, a wrong PIN was refused, and the photo in the vault was still there. A test build with made-up failures of the vault's key: with the key lost, a vault that had been emptied took a photo again, also shown after a restart; with a key that only didn't answer, nothing was added, the photo stayed in the library, and the vault worked again later. With the vault's list taken away the photo was shown again and could be opened. Turning the phone kept the vault's page open. Not tried: a phone that really lost its key, a photo left by an add that was cut off (checked with unit tests only), typed text while turning, and the changed line in Dutch, German and French.

### Fixed
- **An empty vault that took no photos.** When a phone update had cost the vault its key, the vault said "Your photos are still here" and refused every new photo, although it was empty. It now makes a new key. That only happens with no photo or video in the vault, and not when the phone's secure storage just doesn't answer.
- **Photos that no list knows are shown again.** When the vault's list was missing, or adding a photo was cut off before it was listed, the vault looked empty or left it out without a word. Such a photo is listed again from the file itself, under a made-up name; one that can't be opened is counted.
- Turning the phone keeps the page you are on and what you were typing.

## v0.16.1 (2026-12-24)

Checked before this release was published, with test builds on a Samsung Galaxy S9 and made-up photos. The fault was first seen in 0.16.0: after one failed answer the vault was called empty while the photo was still in it. Updating that to this version brought the photo back, together with one added since, and every photo file stayed the same byte for byte. Also seen: the secure storage failing for a while, a lost vault key, the app closed while the vault's list was being saved, and a lost PIN key with the vault opened again afterwards by a pretend fingerprint, and once by resetting the lock with a pretend screen lock. In builds shrunk like the released ones: updating from 0.16.0 with the app lock on, a wrong and the right PIN, and a second start. Not tried: a real fingerprint, and resetting the lock with a real screen lock.

### Fixed
- **The vault could look empty while your photos were still in it.** When the phone's secure storage didn't answer once at the start, GalleryCtrl put the vault's list aside and never looked at it again. Now it asks again, and if the vault still can't be opened it says so: your photos are still there, and nothing in the vault is changed until it opens. A list that an older version put aside is found again and added to what is in the vault now.
- If the key of the vault is really gone, the vault says that too, keeps everything, and only empties itself when you ask for it.
- **"Wrong PIN" for the right PIN after a phone update.** The PIN is checked with a key in the phone's secure hardware, and after a system update some phones can't use that key any more. GalleryCtrl now asks the hardware itself. If the key is lost, the lock screen says so, your fingerprint opens it, and you choose a PIN again; everything stays, also the vault. Without a fingerprint, the phone's screen lock lets you reset the lock and keep everything. If the secure storage only didn't answer, it says that instead, and it doesn't count as a wrong try.
- With the phone on its side, the PIN digits are next to the dots instead of below the edge of the screen.

### Security
- New keys are no longer made in the separate security chip but in the phone's ordinary secure hardware, and a key that still works moves over by itself at the next unlock with the PIN. This gives up some protection against someone who takes the phone apart, for keys that survive a phone update.
- The PIN's key is only replaced after the new copy was read back and opened, and nothing is deleted before that.
- The vault's own key is only made for a vault with nothing in it, so it can't take the place of one that didn't answer.

## v0.16.0 (2026-12-23)

Checked before this release was published, with test builds on a Samsung Galaxy S9 and made-up pictures: updating from 0.15.4 with the app lock on works, and tapping the active Photos or Albums tab goes back to the top. An export with three photos and a video, written by the Linux app's own code, was brought into the vault; restored to the library, all four files were identical to the originals. A wrong password, another kind of file, bringing in the same export again and an import cut off by stopping the app were tried too. A real export from a Linux phone was not.

### New
- **Bring in a vault export.** GalleryCtrl for Linux can write its vault to one password-protected file. The new button at the top of the vault (**Albums > Vault**) opens such a file: give its password, and the photos and videos in it are added to this vault, encrypted with this phone's own key. Nothing decrypted is written anywhere on the way. What was already in the vault is skipped, so an import that was cut off can simply be done again.

### Fixed
- **Tap the tab you're on to go back to the top** of its page, in the bar at the bottom and in the side rail in landscape. Until now that did nothing.

## v0.15.4 (2026-12-21)

No change to the app itself.

### Security
- **Releases are now really signed with APK Signature Scheme v3 as well as v2**, with the same key: updates install as before. The notes of 0.15.3 said so already, but that build was still signed with v2 only.
- Every release build is now checked for new permissions, for libraries with known vulnerabilities, and for leftover logging.

## v0.15.3 (2026-12-18)

Checked on a test phone (Galaxy S9, Android 16) with made-up photos, updating from 0.15.2.

### Fixed
- **Photos are in the right order again:** newest first, by the date a photo was taken. Before, days were listed oldest first after "Today", and files without a date taken came out of place.
- **The photo viewer in the light theme:** its buttons were white squares with white icons. The viewer now always uses the dark look, with a light clock and icons in the status bar.
- The slideshow and "more" buttons at the top of the viewer no longer touch.
- The current tab always shows its name when there is room for it; single-line texts end in an ellipsis instead of being cut off.

### Security
- **The vault never shows in screenshots, screen recordings or on a cast screen**, whatever "Hide in screenshots" is set to. That also goes for photos opened from it.
- The keyboard is asked not to learn from what you type in GalleryCtrl. Words it already knows are still suggested.
- Releases are signed with APK Signature Scheme v3 as well as v2, with the same key: updates install as before.

## v0.15.2 (2026-12-16)

Checked on a phone (Android 17) with photo access denied (no photos of the phone's owner were opened): the first screen, You and Settings, Back, large text and landscape. The viewer change below was checked against the code, not on the phone.

### Fixed
- **The photo viewer gets the whole screen in landscape.** On a phone held sideways the side rail with the tabs stayed next to an open photo; it now only shows on the tab screens.
- **A launcher shortcut works after Android closed the app in the background.** Opening GalleryCtrl that way after Android had ended it to free memory could ignore the tab it was opened for; an intent the app already handled is never taken twice.
- **Large text and display size: every tab fits.** The selected tab's label now gives way (it is left out when it doesn't fit whole) instead of pushing the other tab out of the bar; the bar no longer adds a second side margin. The tab keeps its name for TalkBack.
- **Settings switches show their whole explanation** instead of cutting it after three lines.
- **Empty and error messages stay clear of the tab bar** and scroll when they don't fit (large text, landscape).
- **Landscape: nothing sits under the navigation buttons or the camera cutout.** The background still runs edge to edge.
- **Quick double Back can't leave an empty screen** (Back is ignored while a screen is still opening, and never closes the first one).

### Documentation
- README: GalleryCtrl bundles no fonts (it uses your phone's), so the font licence note and file are gone.

## v0.15.1 (2026-12-15)

The new position of the tab bar was checked on a phone with a debug build before this release was published; the rest is built and checked by CI.

### Changed
- **The floating tab bar sits lower.** It is now 12 dp above the navigation bar instead of 28 dp, so it sits closer to the bottom edge and covers less of the screen. Everything that floats above it (buttons and pop-up messages) and the room left at the end of lists move down with it, so the gaps stay the same.

### Documentation
- README: the Ctrl series table now lists DiagCtrl, the new offline phone test and report app. Docs only; the app itself is unchanged.
- README: the Ctrl series table now lists AuthCtrl, the new offline two-factor authenticator (TOTP, HOTP, Steam, Yandex and mOTP codes in an encrypted vault, with Aegis-compatible backups). Docs only; the app itself is unchanged.

## v0.15.0 (2026-12-04)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New
- **Drag to select.** Long-press a photo and, without lifting your finger, slide across the grid: every photo between the first one and the one under your finger is selected, like in Google Photos. Slide back to shrink the selection again. Start on a photo that is already selected and the slide unselects instead. Move your finger to the top or bottom edge and the grid scrolls along, so you can select across days. A light tick confirms each change.

### Changed
- Tapping photos to add or remove them while selecting works as before; a long-press without sliding still selects that one photo (or unselects it if it was already selected).

## v0.14.0 (2026-12-04)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New
- **A hidden easter egg.** Keep pinching in past the maximum zoom and the viewer says "Enhance!".

### Changed
- **System fonts only.** The app no longer bundles its own fonts: numbers, IDs and other fixed-width text now use your phone's built-in monospace font, and everything else uses the system font as before. The app is a little smaller too.

## v0.13.0 (2026-12-04)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed
- **New look: Ctrl Tonal.** The background glows are gone. Every screen is built from deep, dark tones in one colour family (soft light ones in light mode), with cards as solid rounded blocks one tone above the background instead of glass.
- **Colours follow your wallpaper.** With "Colour from wallpaper" on (the default), the background, cards, text tones and accent all come from your wallpaper. Turn it off in Settings and the same tones are worked out from the app's own colour instead.
- **Buttons and the selected tab** use the accent: main buttons are filled with it, and the selected tab sits on a soft pill of a deeper accent tone instead of a white (or black) pill.
- **Stronger blur** on the floating tab bar: what scrolls under it is blurred more, and the bar is more see-through. "Reduce transparency" in Settings still makes it solid.
- **Switches** are one solid accent colour when on (no more two-colour gradient).

## v0.12.0 (2026-12-03)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New
- **New look: Ctrl Island.** Cards and settings lists now sit in frosted-glass islands with rounded corners and a thin edge, over a true-black (or light) background with soft glows in two colours. Text inside cards keeps clear of the edges.
- **New app icon.** A drawn tilted photo on blue on a tile that follows your phone's theme: light in light mode, dark graphite in dark mode. With themed icons turned on, it takes your system colours like the other icons.
- **Reduce transparency** (Settings): turns the glass into solid panels and switches off the blur, if you find it easier to read or want to save a little battery.

### Changed
- **Colours from your wallpaper are now on by default.** The accent and the second glow colour come from your wallpaper (Material You). To keep the app's own orange, turn off "Colour from wallpaper" in Settings; if you had turned it off before, it stays off.
- **Switches** run from the accent into the second colour when on, the knob is white and springs across, and the phone gives a light tick when you flip one.
- **Tab bar**: the floating tab bar is frosted glass that blurs whatever scrolls under it, and the selected tab is a soft tint of the accent instead of a solid white (or black) pill.

## v0.11.3 (2026-12-03)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **Videos are no longer squashed.** Tall videos (most phone videos) were stretched to the full width of the screen and then squeezed to fit the height, so people and things looked flattened. Videos now keep their own shape: wide videos fill the width, tall videos fill the height, with black bars where needed.
- **The status bar stays black while you look at a photo or video.** The tinted, glowing strip of the main screens was drawn over the top of the viewer; the viewer now has a plain black status bar.

## v0.11.2 (2026-12-03)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **Text and icons are readable again.** The previous version made screen backgrounds see-through to show the glow, and on those screens text and icons without their own colour, such as screen titles, list names and top-bar icons, fell back to black on the dark background. They use the theme's text colour again.
- **No more bright blocks in lists.** Every row drew its glow past its own edges, so the rows stacked their glow on top of each other and the top of a list showed a bright, hard-edged block of colour. Each row now draws only its own part of the glow, so the glow looks the same as on the rest of the screen.
- **Labels above the big number are no longer cut off.** The first and last letters of the small labels at the top of the main card (for example the label on the left and the sort order on the right) were clipped by the card's rounded corners, left over from when the card had a box.

## v0.11.1 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **The status bar is no longer black.** The app asked Android to paint the status bar (and the navigation bar) a solid colour, which your phone draws over the app. Both are now see-through, so the accent glow carries on behind the clock and icons, and the gesture bar sits over the app instead of a black strip.
- **The glow on every screen.** Screens, top bars, tab rows and the lock screen used to paint a plain background over the accent glow, so it only showed on some screens, or only behind the status bar. They now draw the same glow, lined up with the rest of the app, so it looks the same everywhere and nothing shows through when a list scrolls under a top bar.
- **A softer status bar over pictures.** The layer behind the clock is now slightly see-through (92%), so over a backdrop or artwork it reads as a soft shade rather than a solid band, while text that scrolls under it stays hidden.

## v0.11.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **The status bar follows the theme.** The strip behind the clock and icons now shows the app's soft accent glow over its background instead of plain black (or white), and lists scroll softly under it instead of stopping at a hard edge.

## v0.10.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **Your phone's own font.** All text now uses your phone's system font (Roboto, or the font your phone maker uses) instead of the bundled Instrument Sans, so the app matches the rest of your phone. Numbers and code keep JetBrains Mono. The app is a little smaller because it no longer carries its own font.
- **A floating tab bar.** The tab bar at the bottom is now a rounded pill only as wide as its tabs, centred, slightly see-through with a soft shadow and no outline. The selected tab is a round white pill (black in light mode) with its name; the others show just their icon.
- **A smaller tab title.** Each tab's title is now 24-point semibold instead of the big bold heading, and sits right under "GalleryCtrl", so lists start higher on the screen.
- **Icons in small tiles.** Icons in lists and settings sit in small rounded grey tiles, and grey icons are drawn in the text colour so they're easier to see.

## v0.9.1 (2026-12-02)

Built and checked by CI only: not yet run on a phone when it was published.

### Fixed

- **"Colour from wallpaper" now reaches every control.** With the switch on, standard controls such as loading spinners, text cursors and selections, sliders and date or time pickers also take your wallpaper's colour instead of staying in GalleryCtrl's own colour.

## v0.9.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New

- **Colour from wallpaper.** A new switch in Settings, "Colour from wallpaper", lets GalleryCtrl use your wallpaper's colour (Material You) as its accent instead of its own, for the glow, switches, highlights and anything else in the accent colour. It's off by default; black, white and the rest of the look stay the same.

### Changed

- **No more boxes.** Lists, settings groups, cards and stat tiles no longer sit in grey boxes: everything is straight on the background, separated by spacing and thin lines, like AdCtrl.
- **The big card at the top is no longer a coloured box.** Its big number and text now sit straight on the background in white (black in light mode), with the accent kept for highlights.
- **A simpler header.** The top of each tab shows "GalleryCtrl" small and grey instead of the capitalised wordmark.
- **Main buttons are white pills** (black in light mode), like in the other Ctrl apps.

## v0.8.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **A new look: Pulse.** GalleryCtrl gets the calmer, more modern design that AdCtrl got first, replacing the violet "Signal" look. Dark mode is now pure black with deeper, borderless cards; light mode is a soft cool white. Dark or light still follows your phone.
- **A colour of its own.** GalleryCtrl's accent is now orange instead of violet, so each Ctrl app is easy to tell apart while they all share the same look.
- **A soft glow.** A faint orange glow sits behind the top of the screen.
- **The selected tab is a white pill** (black in light mode) in the tab bar, instead of a violet one.
- **Main buttons are white pills** (black in light mode) instead of violet rounded rectangles.
- **Rounder controls.** Switches, chips, small buttons and the profile picture are now fully round.
- **A new font.** Text uses Instrument Sans instead of Space Grotesk, and small labels use it too instead of a monospaced font, so the app reads more calmly.
- **Cards no longer have outlines**; they stand out from the background by their colour alone.

## v0.7.0 (2026-11-22)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

**Before updating, make a copy of anything precious in the vault** (restore it to your library, or back it up some other way): this version converts the vault's files to a new format the first time it starts. The conversion never deletes an old file before its new copy has been read back and checked, but it has not been run on a phone yet.

### Security

- **The vault asks for its PIN again.** With the app lock on and *Settings > Vault > Ask for the PIN for the vault* on (the default), opening **Albums > Vault** now shows the PIN pad (and offers your fingerprint) every time, even though the app is already unlocked. Before, the vault opened straight away, so anyone you handed the open gallery to could look inside. It uses the same PIN, fingerprint and wrong-PIN lockout as the app lock (wrong guesses here count towards the same waiting time). Back or *Cancel* leaves without opening it. Leaving the vault, or the app locking, closes it again. The PIN screen is kept out of screenshots, like the app's own lock screen.
- **"Forgot PIN?" now needs your phone's own screen lock.** Resetting the lock deletes everything in the vault and turns the app lock off, so it was a way past the lock (and a delete button) for anyone holding your unlocked phone. Now, after *Reset the app lock*, Android asks for your phone's screen lock (PIN, pattern, password or fingerprint) first; nothing is deleted if you cancel. If your phone has no screen lock at all, the confirmation dialog is all there is, as before. The dialog still warns that the vault will be deleted.
- **"Hide in screenshots" applies from the very first frame.** GalleryCtrl (and its *Open with* viewer and photo picker) now starts out hidden from screenshots and holds its first frame until your saved settings are read (at most half a second), instead of showing a few frames with the default settings.

### Changed

- **New vault format: videos of any size play, seek and restore.** Before, a vault file was one encrypted stream that the phone's secure hardware only hands back once the whole file is in memory, so large videos (a few hundred MB and up) failed to play or to be restored, and every vault thumbnail decrypted the whole original. Now every file gets its own random key (protected by the vault key in the secure hardware, as before) and is encrypted in 64 KB pieces that are each checked on their own:
  - Vault videos stream straight from the encrypted file while you watch, and seeking works. No decrypted copy is written to the phone's storage any more.
  - *Restore to library* copies piece by piece, so any size works.
  - Large vault photos (over 64 MB) are decoded from the encrypted file directly instead of through a decrypted copy.
  - Each item now has a small encrypted thumbnail, so the vault grid loads quickly; vault videos now get a thumbnail too.
  - Anything changed, swapped or cut off in a vault file is refused rather than shown.
- **Your existing vault is converted once, safely.** At the first start of this version, GalleryCtrl converts the vault's files in the background, smallest first. The vault shows *Updating the vault's encryption: N left* meanwhile; everything stays viewable. For each file it writes the new copy, reads it back completely and compares it with the original, and only then deletes the old file. If the app is closed or the phone switches off half-way, it carries on at the next start; no file is ever deleted before its new copy has been checked. A file that can't be converted (too large for the old format to decrypt in memory, or not readable right now) stays exactly as it is, still opens the old way, and is tried again at the next start; the vault then says how many are left in the old format. To give big old files the best chance, GalleryCtrl may now use more memory when it needs to (Android's "large heap").
- **Smoother return from the viewer and between tabs.** Coming back to Photos or Albums no longer reads your whole library again (the library is already followed for changes), and grouping photos by day and listing albums for a changed library happens in the background instead of stalling the screen. A grid you return to keeps its grouping, so it shows straight away.
- **Less work in the background.** While GalleryCtrl is in the background, changes to your library made by other apps (a camera burst, a download, a sync app) no longer each trigger a full re-read; GalleryCtrl notes that something changed and reads the library once when you come back. A running slideshow also pauses while GalleryCtrl isn't on screen.

### Fixed

- **Moving to the vault and then leaving the screen.** If you left the grid or viewer while photos were being encrypted, they ended up both in the vault and still in your library, without the delete request. Moving now always finishes, and Android's request to delete the originals appears as soon as GalleryCtrl is on screen again. If some items couldn't be moved, a message says how many; they stay in your library.
- **A failed restore no longer looks like it worked.** If *Restore to library* fails, a message says so and the item stays open in the vault (before, the viewer just closed). A restore that has started now also finishes if you leave the vault.

## v0.6.0 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Added

- **GalleryCtrl in French and German, following the phone's language.** Every screen, setting and message now also has a French translation (polite "vous", as Android itself uses) and a German one (informal "du", as modern Android apps use). Android picks French or German when your phone is set to that language; otherwise GalleryCtrl stays in English, or Dutch as before. GalleryCtrl now also tells Android which languages it has (English, Dutch, French, German), so you can choose one for GalleryCtrl alone in Android's per-app language setting. Search by date already uses the phone's language for month names, so "juin 2024" or "Juni 2024" works like "june 2024".

## v0.5.0 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New

- **Pin folders to the top of Albums.** Long-press a folder in **Albums** and tap *Pin to the top*. Pinned folders come first, in the order you pinned them, with a small pin on their picture. Long-press again and tap *Unpin* to put one back in the usual order.
- **Hide folders.** Long-press a folder in **Albums** and tap *Hide folder* (for example a chat app's stickers or a game's screenshots). Its photos and videos are then left out of Photos, Albums, Favourites, Videos, search, On this day and the duplicate finder. **Settings > Library > Hidden folders** lists them; tap one to show it again (a folder that no longer exists on the phone can be forgotten the same way).
  - Hiding only tidies up GalleryCtrl. The files stay where they are, nothing is moved or locked, and other apps still see them. Use the vault for private photos.
  - At start, the grids wait until your settings are read, so a hidden folder doesn't show for a moment.
- **Fast scroll with a date bubble.** In Photos, albums, search results and On this day, a handle appears on the right edge while you scroll a long grid (120 items or more). Drag it to jump through the library; a bubble next to your finger shows the month and year you're at. It fades out a moment after scrolling stops.
- **Storage page.** **Albums > Storage** shows how much space your library takes: in total, photos and videos separately, the vault, how much is still free on the phone and what share of the used space is your library. Below that: the 12 biggest folders and file types (JPEG, HEIC, MP4, …) with a bar for their share, and the 20 largest files; tap one to open it. Everything is added up on the phone from the sizes Android's media library already knows; no file is read for it. Hidden folders are counted too, since they take space all the same. The free space comes from Android and needs no permission.

- **Move, copy and rename.** Select photos and videos (long-press) and tap the new **⋮** button in the selection bar, or open **⋮ More** in the viewer:
  - *Move to…* and *Copy to…* show every folder on the phone that has photos or videos, plus *New folder* (made in Pictures, where Android allows both photos and videos). Moving keeps the file as it is and only changes its folder.
  - *Rename* (one item at a time) changes the name; the ending (.jpg, .mp4, …) stays.
  - Moving and renaming change files other apps made, so Android first asks "Allow GalleryCtrl to modify…"; nothing changes if you say no. Copying makes new files that belong to GalleryCtrl, so it needs no confirmation; a progress dialog shows while it runs, and a copy that fails half-way is removed rather than left half-written. A toast says how many were done, and how many couldn't be (for example a folder another app keeps for itself).
  - Still no "all files" access: everything goes through Android's media library, as delete and favourite already did. Nothing is ever deleted by these.
- **Animated pictures play.** GIFs and animated WebP, AVIF and HEIF pictures now play in the viewer (they showed only their first frame before), also while zoomed. They pause when you swipe to another photo. A picture with a single frame shows exactly as before.
- **A better video player.** Under the video there is now a row with *one frame back*, the *playback speed* (0.25×, 0.5×, 1×, 1.5× or 2×; tap it to choose) and *one frame forward*. Stepping a frame pauses the video first and lands on the exact frame (the step follows the video's own frame rate, or 1/30 s when the file doesn't say). A speed you choose stays while the video is open, also after pausing. Android's own controls (play, pause, the position bar) are unchanged. This works for vault videos too. The video and its row now stay clear of the viewer's top and bottom bars.

- **Open photos and videos from other apps.** GalleryCtrl now shows up under "Open with" when a file manager, chat app or browser opens a picture or video. It opens just that one file, in that app's screen: pinch and double-tap to zoom, animated pictures play, videos get the player with speed and frame steps. GalleryCtrl keeps no copy of it, and needs no access to your library for it (the other app gives access to that one file only). If the file can't be read, a message says so.
- **GalleryCtrl as a photo picker.** When an app asks you to choose a photo or video ("Choose from gallery", attach a picture, a new profile photo), GalleryCtrl is offered. It shows your library, only the kind of file the app asked for (photos, videos or both, or one exact type), newest first with the fast-scroll handle; the folder button switches to one folder. Tap a photo to hand it over, or, when the app allows several, tap to select them and then **Done**. The app gets read access to exactly the files you chose and nothing else. Hidden folders and the vault are never offered.
- Both open behind the app lock when it is on, and follow *Hide in screenshots* and *Hide in recent apps*, like the rest of GalleryCtrl.

- **Back up and restore settings.** **Settings > Back up and restore** saves GalleryCtrl's settings to a JSON file in a place you pick (Downloads, a USB stick, a cloud folder), and restores them from one, for example on a new phone. The file holds the grid size, On this day, the slideshow speed, the privacy options and your hidden and pinned folders (by folder, with their names), and nothing else: no PIN, no keys, nothing from the vault and no photos.
  - Restoring first shows the file's date and which hidden and pinned folders it has, and asks before replacing anything.
  - A restore never makes GalleryCtrl less private: it can turn on *Hide in screenshots*, *Hide in recent apps* and *Ask for the PIN for the vault*, or make *Lock again* sooner, but never turn them off or make the lock wait longer. The app lock itself and its PIN are never in the file.
  - Files that aren't GalleryCtrl settings, or come from a newer version, are refused with a message.

### Changed

- **GalleryCtrl speaks Dutch.** With your phone set to Dutch (Nederlands), every screen, button, message and setting is now in Dutch (Belgian Dutch, informal "je"); with any other language it stays English. Android picks the language from the phone, so there is no setting for it in the app (Android's own per-app language setting works too). Names such as GalleryCtrl, Ultra HDR, JPEG and units stay as they are. Dates, months and the search by date follow the phone's language, as before.

## v0.4.0 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published. It is the first release built with the new build tools (Android Gradle Plugin 9, stricter code shrinking), so update over your installed version and check that your data and settings are still there.

### Faster and smoother

- **The duplicate finder is much quicker on a big library, and finds exactly the same groups.** Three things changed in **Albums > Duplicates**:
  - *Comparing.* Every photo used to be compared with every other photo (for 20,000 photos that's about 200 million comparisons). Two photos only count as similar when their 64-bit fingerprints differ in at most 4 bits, and then at least one of five slices of the fingerprint must be exactly the same in both. So GalleryCtrl now only compares photos that share a slice. This is a shortcut that can't miss a pair; a test compares its result with the old every-pair method on thousands of made-up libraries (`DuplicateGroupsTest`). The groups, the order inside a group and which photo is marked **Best** are unchanged.
  - *Reading.* Thumbnails are fingerprinted 4 at a time instead of one after the other.
  - *Looking again.* After **Keep best** the list is worked out again. The fingerprints of photos already looked at are now remembered, so that takes a moment instead of reading every thumbnail again. They are kept in memory only, never written to storage, dropped for photos that are gone or changed, and forgotten when the app locks or closes.
- **The duplicate finder no longer empties the grid's thumbnail memory.** It used to put a small thumbnail of every photo in the same memory the grids use, pushing out the thumbnails you had been looking at, so the Photos tab had to load them again afterwards. Its thumbnails are now used once and freed straight away.

- **On this day shows up sooner the first time.** To know on which day a photo was taken where it was taken, GalleryCtrl reads the date inside the photo file, for the photos from around today's date in earlier years. It used to read them one after the other; it now reads 4 at a time. Which photos are shown, and in which order, is unchanged.

- **The Photos tab fills in sooner when the app starts with a big library.** The whole library used to be read before the first photo was shown. Now the newest 500 photos and videos are shown as soon as they've been read, and the rest follows a moment later in the same grid, at the same place. Only the Photos tab does this, and only at the first load after the app starts. Albums, search, On this day and duplicates still wait for the whole library, so their counts and results are never half-done; later refreshes replace the list in one go as before.
  - If you open a photo in that first moment, the viewer pages through those newest 500 until you go back to the grid.

### Security

- **The signing key is no longer available to the build.** Nothing in the app changed. Until now the release key and its passwords were present in the same GitHub Actions job that runs Gradle, so any build plugin or library could in principle have read them. The build job now has no secrets at all and produces an unsigned APK. A separate job, which checks out no code and runs no Gradle, signs it with `apksigner`, and then refuses to hand it on unless it is signed by exactly the certificate published in SECURITY.md and README.md and its contents are identical to what the build job made. Releases are signed with the same key and the same signature scheme (v2) as before, so updates install as usual. The release job itself has not run with the new workflow yet; the next version will be the first.
- **The build checks that the published fingerprint and the enforced one are the same.** If `build.yml`, SECURITY.md and README.md ever disagree about the signing certificate, the build fails.

### Project

- **Builds no longer use a saved Gradle cache.** Other Ctrl apps had builds fail with "Dependency verification failed ... from repository Gradle Central Plugin Repository", and keep failing until the caches were deleted by hand. The cause (found on DateCtrl): with a restored cache Gradle still fetches the plugin files from Maven Central on every build; when Maven Central can't be reached for a moment, Gradle takes the Kotlin plugin "marker" file from the Gradle plugin portal instead, the portal serves a different file under the same name, verification rightly refuses it, and the failed run then saved that state as the cache for every later run. Now every build and the weekly code scan start from a clean Gradle home, and the plugin portal is no longer a plugin source at all (`settings.gradle.kts`): everything the build needs is on Maven Central and Google's Maven. Dependency verification itself is unchanged and as strict as before. Builds take a little longer.

### Changed

- **Newer build tools and libraries; nothing changes in how GalleryCtrl looks or works.** GalleryCtrl is now built with the current stable toolchain: Android Gradle Plugin 8.11.1 → 9.5.1, Gradle 8.14.3 → 9.9.2, Kotlin 2.2.0 → 2.4.21 (with its Compose and serialization compiler plugins) and Compose BOM 2025.07.00 → 2026.09.00 (Compose 1.12.1, Material 3 1.4.0). The libraries move to the versions the newest Ctrl apps use: AndroidX Activity 1.10.1 → 1.13.0, Core 1.16.0 → 1.18.0, Lifecycle 2.9.1 → 2.10.0, Navigation 2.9.1 → 2.9.8, DataStore 1.1.7 → 1.3.0, kotlinx.serialization 1.9.0 → 1.13.0 and kotlinx.coroutines 1.10.2 → 1.11.0. No library was added, and the app is still Google-free and offline (CI checks both).
- **Compiled against the Android 17 SDK.** Compose 1.12 needs `compileSdk` 37, so that goes from 36 to 37. The Android versions GalleryCtrl runs on and targets are unchanged (`minSdk` 35, `targetSdk` 36), so Android treats the app exactly as before.
- **The app is shrunk by a newer R8.** Android Gradle Plugin 9 compiles Kotlin itself (the separate Kotlin Android plugin is gone from the build files) and brings the R8 version that understands Kotlin 2.4; the release APK is about 4% larger (3.25 MB → 3.39 MB). GalleryCtrl's own keep rules are unchanged. The new R8 shrinks differently from the old one (stricter keep rules, resources removed together with unused code, classes repackaged), so the release build needs a run on a phone before the next version is published.
- The checksums Gradle verifies every download against (`gradle/verification-metadata.xml`) were regenerated on CI for the new versions. Built and checked by CI only; not yet run on a phone.

## v0.3.0 (2026-11-20)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Removed

- **The photo map is gone.** **Albums > Map** and everything behind it were removed at the owner's request: the pins and numbered clusters, the simple world map with country outlines, the Mapsforge map from a `.map` file, the layers button with *Choose a map file*, *Use the simple map* and *Where to get map files*, and the scan that read the GPS position of every photo in your library to place the pins.
  - **What stays:** a photo's **Info** still shows its location (as coordinates) when the file has one, so the "Access media location" permission stays and is still asked for together with photo access. On this day is unchanged; it only ever read dates. Grids, albums, search, duplicates, the vault, the viewer, sharing and settings are untouched.
  - **Your photos and your map files are not touched.** A `.map` file you picked stays where it is on the phone; GalleryCtrl just no longer reads it. At the first start after updating, GalleryCtrl gives back the permission Android kept for reading that file and deletes the saved choice of map file. That was the only such permission the app ever held.
  - **Smaller app:** the Mapsforge libraries (with AndroidSVG, which came with them) and the built-in Natural Earth country outlines were removed from the app, along with their shrinker rules, their credits in the README and the map's unit tests.
  - GalleryCtrl now reads where a photo was taken only when you open that photo's Info. Nothing goes through your library for locations any more.
  - **Not tested on a phone.** The removal, and the one-time clean-up at the first start, were only built by GitHub (CI), never run on a device.
- **"Remove location when sharing" is gone.** The setting, and the whole Sharing group in Settings, were removed at the owner's request. Sharing now always hands the original photo or video to the app you pick, exactly as it is in your library, including the place it was taken if the file has one. Before, with the setting on (the default), JPEG, WebP, PNG and HEIC photos were shared as a copy without their GPS position.
  - If a file must not carry its location, remove it before sharing. Photos taken with CameraCtrl don't record a location in the first place; photos from other cameras, downloads or chat apps may.
  - GalleryCtrl no longer makes copies to share, so the file provider that served those copies was removed from the app, and copies left in the cache by an older version are deleted at the next start.
  - The "Access media location" permission stays: Info still uses it.
  - An earlier unreleased change on `main` that made this setting refuse or rewrite videos and other file types was removed with it and never shipped.
- **Not tested on a phone yet.** Both removals above were only built by GitHub, never run.

### Faster and smoother

- **Selecting photos no longer stutters in a big library.** The grid used to sort every photo into its day again on each tap while selecting, each change of the grid size and each redraw. It now does that once per list (and again only when the library, the list shown or the phone's time zone changes). What you see is the same.
- **Smoother scrolling:** day headings and photo tiles are now told apart in the grid, so Android reuses a tile for a tile and a heading for a heading.
- **Thumbnails you've already seen show at once.** A photo scrolled back into view used to be an empty square for a moment even when its thumbnail was still in memory; it's now drawn straight away.
- **A fast scroll no longer starts hundreds of thumbnail reads.** At most 4 thumbnails are read at a time. Photos that have already scrolled off the screen are skipped instead of being read anyway, and a read that's under way is told to stop. This saves battery and makes the thumbnails you're actually looking at appear sooner.
- **Search no longer freezes while you type.** Matching names, folders and dates against the whole library now happens in the background. The previous results stay on screen until the new ones are ready, and "No results" shows only once the search is done. The results are the same as before.

## v0.2.0 (2026-11-13)

On this day gets its own page and includes videos, and there's a new offline photo map.

### New

- **On this day, as a page.** *See all* next to the On this day row at the top of Photos, or **Albums > On this day**, shows every photo and video from today's date in earlier years, grouped by year with how long ago it was.
- **Videos in On this day.** Videos from this date in earlier years now show too, not only photos.
- **Photo map.** **Albums > Map** shows your photos that have a GPS location as pins. Pins close together are grouped into a numbered circle that splits up as you zoom in; tap a pin to see its photos and open them in the viewer. Pinch to zoom, drag to move, double-tap to zoom in.
- **Works without internet.** Out of the box the map is a simple world map with country outlines (Natural Earth), built into the app. For streets and places, download a Mapsforge `.map` file for your region (for example from download.mapsforge.org, the same maps MapsCtrl uses) and pick it with the layers button > *Choose a map file*. GalleryCtrl reads it where it is and never downloads anything; *Use the simple map* switches back.

### Changed

- **On this day uses the day the photo was taken where it was taken.** A photo from 23:30 on a holiday in New York counts for that day, even though it was already the next morning at home. GalleryCtrl uses the camera's own clock (or the time zone stored in the photo) when it has one.
- **Leap days:** photos from 29 February show on 28 February in years without a 29 February.
- "1 year ago" instead of "1 years ago" on the On this day row.

### Privacy

- The map only shows photos from your library that already have a location; vault items never appear. Locations are read on the phone, kept in memory only and forgotten when the app locks; GalleryCtrl never saves or sends them. "Remove location when sharing" still applies to everything you share from the map or On this day.
- GalleryCtrl still has no internet permission. *Where to get map files* opens download.mapsforge.org in your browser, only when you tap it.
## v0.1.1 (2026-11-13)

A security and privacy update for the vault and for sharing.

### Security

- **The vault's list is encrypted too.** The names, dates and sizes of what's in your vault are now encrypted like the photos themselves. The old readable list is converted and wiped the first time you open GalleryCtrl after updating.
- **Vault photos are no longer written to storage to show them.** Photos and their thumbnails are decrypted in memory only. Only a video you play still needs a temporary file in GalleryCtrl's private cache; it's overwritten and deleted when you leave the vault, when the app locks, and at the next start if GalleryCtrl was closed while a video was open.
- **Restoring from the vault** goes straight from the encrypted file into your library, with no unencrypted copy in between.
- **"Forgot PIN?" now also deletes the vault's key,** so nothing left behind on the phone's storage can be decrypted any more.
- A damaged or half-written vault file is never shown or restored half-way.

### Privacy

- **Sharing never leaks your location by accident.** Before, if GalleryCtrl couldn't remove the location from a photo (for example some HEIC photos), the photo was shared with its location. Now the shared copy is checked, and a photo whose location can't be removed isn't shared; a message tells you, and you can turn off "Remove location when sharing" to share it as it is. Location stored in a photo's XMP data is removed too.

### Performance

- Preparing photos to share happens in the background, so the app doesn't freeze when you share many large photos.
- Vault thumbnails are kept in memory while you scroll instead of being decrypted again.
- Less work on the main thread when GalleryCtrl starts.

## v0.1.0 (2026-11-12)

The first release of GalleryCtrl: a private, offline gallery.

### New

- **Photos tab** grouped by day with 2 to 6 columns, and **On this day** memories.
- **Albums tab** with every folder, Favourites, Videos, the Vault and Duplicates.
- **Viewer** with swipe, pinch and double-tap zoom (sharper as you zoom on very large photos), Ultra HDR on HDR screens, and video playback.
- **Info** with date, size, folder, camera, lens, exposure and location.
- **Search** by name, folder or date.
- **Select several** to share, favourite, delete or move to the vault.
- **Share without your location** (on by default).
- **Edit** in LumenCtrl or any editor, **Set as** wallpaper or contact photo, and **slideshows**.
- **Duplicate finder** that keeps the best photo of each group.
- **Encrypted vault** (AES-256-GCM, key in the phone's secure hardware), optionally behind your app PIN.
- **Delete means deleted:** no trash bin; Android confirms each delete.
- **Privacy:** no internet permission, limited photo access supported, app lock, Hide in screenshots and Hide in recent apps.

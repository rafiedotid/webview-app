# Template Aplikasi WebView Android (Generik)

Template aplikasi Android yang menampilkan **satu website di dalam WebView**.
Template ini **generik** — bisa dipakai untuk website apapun, bukan cuma
Mirai Pedia. Nilai default saat ini diisi Mirai Pedia, tapi kamu cukup ubah
satu file config, push ke GitHub, dan GitHub Actions akan membangun APK/AAB-nya.

> **Status proyek ini:** siap di-push, **belum di-push ke GitHub**.
> Repo GitHub belum dibuat. Nama repo yang diusulkan: `webview-app` atau
> `mirai-pedia-webview` (akun: `rafiedotid`). Jangan buat repo / push dulu
> sampai nama repo dikonfirmasi.

## Nilai default saat ini

| Pengaturan | Nilai default |
|---|---|
| Website | https://mirai-pedia.com/ |
| Nama aplikasi | Mirai Pedia |
| Package / applicationId | com.miraipedia.app |
| Bahasa | Kotlin, minSdk 24, targetSdk 34 |

## 1. Cara mengubah pengaturan — cukup 1 file

**Buka file `app-config.properties` di root proyek.** Semua pengaturan ada
di situ. Ini 3 baris yang paling sering diubah:

```properties
WEBVIEW_URL=https://mirai-pedia.com/
APP_NAME=Mirai Pedia
APPLICATION_ID=com.miraipedia.app
```

Ubah ketiganya sesuai websitemu, simpan, lalu push — selesai. Tidak perlu
mengubah file lain untuk link, nama, dan package.

Pengaturan lain di file yang sama (semua bisa diubah di situ juga):

| Pengaturan | Artinya | Contoh |
|---|---|---|
| `THEME_COLOR` | Warna tema / aksen aplikasi | `#6879ED` |
| `SPLASH_BACKGROUND_COLOR` | Latar layar splash | `#FFFFFF` |
| `STATUS_BAR_STYLE` | `auto` / `light` / `dark` — warna ikon status bar (lihat bagian 2) | `auto` |
| `ENABLE_JAVASCRIPT` | JavaScript aktif atau tidak | `true` |
| `ENABLE_DOM_STORAGE` | DOM storage aktif atau tidak | `true` |
| `ENABLE_PULL_TO_REFRESH` | Tarik ke bawah untuk refresh | `true` |
| `ENABLE_SPLASH` | Tampilkan layar splash saat dibuka | `true` |
| `ENABLE_FILE_UPLOAD` | Izinkan upload file dari website | `true` |
| `ENABLE_DOWNLOAD` | Izinkan unduhan file dari website | `true` |
| `ENABLE_ZOOM` | Izinkan zoom / cubit layar | `false` |
| `ENABLE_CACHE` | Pakai cache WebView | `true` |
| `ALLOW_MIXED_CONTENT` | Izinkan konten http di halaman https (tidak disarankan) | `false` |
| `USER_AGENT` | User agent khusus (kosongkan = pakai default WebView) | *(kosong)* |

**Catatan penting:**

- Mengganti `APPLICATION_ID` **tidak** perlu mengganti folder kode Kotlin
  (`app/src/main/java/com/miraipedia/app/`). Di Android, applicationId
  (yang ter-install) boleh berbeda dengan package Kotlin — Gradle sudah
  mengatur `namespace` dari nilai di config.
- Jangan hardcode link / nama situs di kode Kotlin atau XML. Semua kode
  membaca nilai dari `app-config.properties` lewat `BuildConfig`.
- **Ikon tidak diatur lewat teks di config** — Android tidak bisa membaca
  PNG dari file `.properties` saat build. Ikon diganti dengan mengganti
  file-nya (lihat bagian 3).

## 2. Aturan status bar — WAJIB kelihatan

Aturan ini sengaja dibuat keras di template ini, jangan diubah:

- **Aplikasi TIDAK fullscreen / immersive.** Status bar Android **wajib
  tetap kelihatan** — jam, baterai, sinyal, dan notifikasi harus selalu
  terlihat.
- **Jangan** pakai `FLAG_FULLSCREEN`, `SYSTEM_UI_FLAG_FULLSCREEN`, atau
  `WindowInsetsController` yang menyembunyikan status bar.
- WebView mulai **di bawah status bar**: layout utama memakai
  `android:fitsSystemWindows="true"` (`app/src/main/res/layout/activity_main.xml`).
- **Warna ikon status bar menyesuaikan tema:**
  - Mode terang: latar status bar terang, ikon **gelap**.
  - Mode gelap: latar status bar gelap, ikon **terang**.
  - Pengaturan `STATUS_BAR_STYLE` di config: `auto` (disarankan, ikut
    mode malam HP), `light`, atau `dark`. Logikanya ada di
    `MainActivity.kt` (`setupStatusBar()`).

## 3. Cara ganti ikon

Ikon default saat ini diambil dari **logo Mirai Pedia** (gelembung chat
biru berisi hati dan huruf "P", dipotong dari file logo asli) — lihat
`icon-master-1024.png` di root proyek.

Untuk mengganti ikon, timpa file-file ini dengan ikon barumu, lalu push.
Ukuran lengkapnya ada di `ICON_GUIDE.md` — baca file itu dulu.

- Master: `icon-master-1024.png` (1024×1024)
- Launcher: `app/src/main/res/mipmap-mdpi|hdpi|xhdpi|xxhdpi|xxxhdpi/ic_launcher.png`
  dan `ic_launcher_round.png` di folder yang sama
- Adaptive: `app/src/main/res/drawable/ic_launcher_foreground.xml`,
  `ic_launcher_background.xml`, dan
  `app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml`

## 4. Fitur yang sudah ada

- WebView full lebar (di bawah status bar, bukan fullscreen) — JavaScript
  dan DOM storage sesuai config
- Pull-to-refresh (SwipeRefreshLayout, bisa dimatikan di config)
- Tombol Back HP kembali ke halaman sebelumnya di WebView
- Splash screen saat aplikasi dibuka
- Link eksternal dibuka di luar WebView: telepon (`tel:`), email
  (`mailto:`), WhatsApp, Telegram, Play Store, dan link ke domain lain
- Upload file (`input type=file`) dan unduhan file (DownloadManager)
- Halaman error / offline yang jelas (`app/src/main/assets/offline.html`)
  dengan tombol "Coba lagi"

## 5. Cara push ke GitHub (repo belum dibuat)

1. Di GitHub (akun `rafiedotid`), buat repo baru — nama yang diusulkan:
   `webview-app` atau `mirai-pedia-webview`. **Buat repo kosong** (jangan
   centang "Add a README", karena README sudah ada di proyek ini).
2. Di komputer, dari folder proyek ini, jalankan:
   ```bash
   git init
   git add .
   git commit -m "Template WebView generik (default: Mirai Pedia)"
   git branch -M main
   git remote add origin https://github.com/rafiedotid/<nama-repo>.git
   git push -u origin main
   ```
   Ganti `<nama-repo>` dengan nama repo yang kamu buat di langkah 1.
3. GitHub Actions langsung jalan otomatis (lihat bagian 6).

## 6. Cara download APK dari GitHub Actions

1. Buka repo di GitHub, klik tab **Actions**.
2. Klik run workflow **Build Android** yang terbaru (centang hijau kalau
   sudah selesai).
3. Di bawah halaman run itu, bagian **Artifacts**, download:
   - `app-debug-apk` — APK debug, bisa langsung di-install di HP untuk coba.
   - `app-release-aab` — AAB release (belum ditandatangani, lihat bagian 7).
4. Kalau mau build lagi, cukup push perubahan apa pun ke branch `main`,
   atau buat tag, misal `git tag v1.0 && git push origin v1.0`.

## 7. Menandatangani release (opsional, untuk Play Store)

AAB release dari Actions **belum ditandatangani** — cukup untuk dites,
belum bisa diunggah ke Play Store. Kalau sudah siap ke Play Store:

1. Buat keystore sekali di komputer (simpan file-nya baik-baik, jangan
   di-commit ke GitHub):
   ```bash
   keytool -genkeypair -v -keystore release.keystore -alias release \
     -keyalg RSA -keysize 2048 -validity 10000
   ```
2. Encode ke base64: `base64 -w0 release.keystore`
3. Di GitHub, buka repo > **Settings > Secrets and variables > Actions**,
   tambahkan 4 secret: `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`,
   `KEY_ALIAS`, `KEY_PASSWORD`.
4. Aktifkan langkah signing di `.github/workflows/android-build.yml`
   (bagian yang masih dikomentari) dan tambahkan `signingConfigs` di
   `app/build.gradle.kts`. Sampai langkah itu diaktifkan, build release
   tetap jalan, tapi AAB-nya belum ditandatangani.

## 8. Build di komputer sendiri (opsional)

- Butuh: Android Studio (atau JDK 17 + Android SDK + Gradle 8.5).
- Buka folder proyek di Android Studio, tunggu sync Gradle, lalu
  Run (tombol ▶) atau Build > Generate Signed / Unsigned Bundle.
- Catatan: di komputer tempat proyek ini dibuat, **Android SDK dan Java
  belum terpasang, jadi build APK belum pernah dijalankan di sini**.
  Build pertama yang terverifikasi diharapkan dari GitHub Actions
  (langkah 5–6 di atas). Jangan mengklaim build lokal berhasil sebelum
  benar-benar dijalankan.

## Struktur proyek

```text
app-config.properties            <- UBAH DI SINI (satu-satunya file setting)
icon-master-1024.png             <- master ikon 1024x1024
ICON_GUIDE.md                    <- panduan ukuran ikon
README.md                        <- file ini
settings.gradle
build.gradle.kts                 <- build root
gradle.properties
app/
  build.gradle.kts               <- membaca app-config.properties
  proguard-rules.pro
  src/main/
    AndroidManifest.xml          <- izin INTERNET
    assets/offline.html          <- halaman offline
    java/com/miraipedia/app/MainActivity.kt
    res/
      layout/activity_main.xml   <- WebView + pull-to-refresh + splash
      values/                    <- strings, colors, themes, config
      values-night/              <- tema gelap (status bar terang ikonnya)
      drawable/                  <- splash + adaptive icon
      mipmap-*/                  <- ikon launcher per densitas
      mipmap-anydpi-v26/         <- adaptive icon
.github/workflows/android-build.yml  <- build APK + AAB di GitHub Actions
```

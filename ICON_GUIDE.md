# Panduan Ikon

Panduan ini Bahasa Indonesia. Ikon default di proyek ini diambil dari
**logo Mirai Pedia** (gelembung chat biru berisi hati dan huruf "P").
File logo aslinya lebar, jadi yang dipakai sebagai ikon adalah **potongan
gelembungnya saja** (tanpa teks "MIRAI PEDIA" — teks sekecil itu tidak
terbaca di ukuran ikon launcher). File master-nya ada di root proyek:
`icon-master-1024.png`.

Kalau kamu ganti website / nama aplikasi di `app-config.properties`,
ganti juga ikonnya dengan cara di bawah ini.

## 1. File master — mulai dari sini

- Buat / siapkan gambar **1024×1024 piksel, PNG, bentuk persegi**.
- **Jangan** dibulatkan sudutnya — Android yang memotong bentuknya
  mengikuti launcher HP.
- Logo / konten penting harus berada di dalam **zona aman tengah** —
  jangan menempel ke tepi, karena tepi bisa terpotong oleh bentuk
  launcher (lingkaran, squircle, dll).
- Simpan sebagai `icon-master-1024.png` di root proyek (timpa file lama).
- Dari file master inilah semua ukuran di bawah ini diturunkan.

## 2. Ukuran yang benar

### Ikon Play Store
- **512×512 piksel, PNG.** Ini ikon yang tampil di halaman Play Store.
  (Bukan file di dalam APK — diunggah terpisah di Play Console saat
  mendaftarkan aplikasi.)

### Adaptive icon (Android 8.0 ke atas)
- Total ukuran: **108×108 dp**.
- Zona aman: **72×72 dp di tengah** (lingkaran aman berdiameter 66 dp).
  Artinya: konten penting — logo, huruf, wajah — harus muat di kotak
  72×72 dp di tengah. Sisanya (tepi 18 dp di tiap sisi) boleh berupa
  latar / hiasan, karena bisa terpotong.
- Kalau memakai PNG untuk depan (foreground) dan latar (background),
  ukuran per densitas:
  - mdpi: **108×108**
  - hdpi: **162×162**
  - xhdpi: **216×216**
  - xxhdpi: **324×324**
  - xxxhdpi: **432×432**
- Di proyek ini adaptive icon memakai file vektor:
  `app/src/main/res/drawable/ic_launcher_foreground.xml` (depan) dan
  `ic_launcher_background.xml` (latar), dipasang lewat
  `app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml`.
  Kalau logomu ada dalam bentuk SVG, konversi SVG itu ke vector drawable
  dan timpa `ic_launcher_foreground.xml` — hasilnya lebih tajam daripada PNG.

### Launcher lama (legacy, Android 7.1 ke bawah)
- mdpi: **48×48**
- hdpi: **72×72**
- xhdpi: **96×96**
- xxhdpi: **144×144**
- xxxhdpi: **192×192**
- File-file ini ada di proyek ini:
  `app/src/main/res/mipmap-mdpi|hdpi|xhdpi|xxhdpi|xxxhdpi/ic_launcher.png`
  dan versi bulatnya `ic_launcher_round.png` di folder yang sama.
  Keduanya diturunkan dari `icon-master-1024.png` — jadi kalau master
  diganti, turunkan ulang kelima ukuran ini (jangan cuma ganti satu).

## 3. Cara mengganti ikon (langkah-langkah)

1. Siapkan gambar master baru **1024×1024 PNG**, logo di zona aman tengah.
2. Timpa `icon-master-1024.png` di root proyek.
3. Turunkan ke ukuran legacy (48 / 72 / 96 / 144 / 192) dan timpa
   `ic_launcher.png` + `ic_launcher_round.png` di tiap folder
   `app/src/main/res/mipmap-*/`. Untuk versi bulat, potong gambar jadi
   lingkaran (sudut transparan).
4. Kalau perlu, perbarui juga `ic_launcher_foreground.xml` /
   `ic_launcher_background.xml` (misal latar bukan putih lagi).
5. Push ke GitHub — GitHub Actions akan build ulang dengan ikon baru.
6. Cek hasilnya: install APK debug dari Actions, lihat ikon di launcher.
   Pastikan logo tidak terpotong dan masih terbaca di ukuran kecil.

## 4. Yang sering salah

- **Logo menempel tepi master** — di HP akan terpotong jadi setengah.
  Beri jarak: logo maksimal sekitar 70% lebar master.
- **Teks panjang di dalam ikon** — di ukuran 48 piksel teks tidak terbaca.
  Pakai markanya saja (di proyek ini: gelembung + hati + "P"), tanpa
  teks "MIRAI PEDIA".
- **Cuma ganti satu ukuran** — misal cuma `xxxhdpi`. HP dengan densitas
  lain akan tetap menampilkan ikon lama. Ganti semua ukuran.
- **Ikon Play Store 512×512 lupa disiapkan** — file ini tidak ada di
  dalam APK; siapkan terpisah untuk diunggah di Play Console.

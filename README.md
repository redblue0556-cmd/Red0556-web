# Temaku — launcher bertema untuk Android

Launcher Jetpack Compose dengan 5 tema: **Kaca Bening** (transparan, memakai wallpaper asli HP),
**Liquid Glass** (kaca di atas gradasi warna), Tengah Malam, Sakura, Hutan.
Tema dipilih lewat baris chip di bawah dan disimpan otomatis.

## Cara pakai
1. Buka folder ini di Android Studio (Koala atau lebih baru), tunggu Gradle sync.
2. Jalankan di HP/emulator (Android 8.0+).
3. Tekan tombol Home, pilih **Temaku**, lalu **Selalu** untuk menjadikannya launcher.

## Catatan
- Efek kaca memakai gradasi putih tipis dan tepi berkilau. Blur latar sungguhan butuh Android 12+ (API 31) dan bisa ditambahkan nanti.
- Tambah tema baru: tambahkan satu `AppTheme(...)` di `Themes.kt`.

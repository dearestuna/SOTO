# Sistem Manajemen Katalog Produk Digital (UAS_SOTO_2505181009)

## 1. Nama dan Ringkasan
Aplikasi ini merupakan perangkat lunak desktop berbasis Java untuk mengelola katalog produk digital yang mencakup layanan top-up gim (TopUpGame) dan paket langganan aplikasi (LanggananDigital). Aplikasi membantu pengelola toko digital mencatat daftar produk, memvalidasi harga serta durasi langganan berkala, mencari dan mengurutkan katalog, serta menyimpan data secara persisten ke basis data MySQL.

## 2. Masalah yang Diselesaikan
Pengelolaan katalog produk digital secara manual sering menimbulkan ketidakkonsistenan harga antar-nominal top-up, kesalahan perhitungan masa aktif paket langganan berkala, serta kesulitan dalam pencarian dan pengurutan item ketika jumlah layanan bertambah. Aplikasi ini menyelesaikan masalah tersebut melalui pemodelan berbasis objek yang memisahkan perilaku produk berkala (Berkala), validasi input dengan custom exception, pola DAO Factory untuk fleksibilitas penyimpanan (MySQL dan memori), serta antarmuka grafis yang responsif.

## 3. Teknologi yang Dipakai
- Bahasa Pemrograman: Java Development Kit (JDK) 17 LTS
- Antarmuka Pengguna (GUI): Java Swing & AWT
- Basis Data & Konektivitas: MySQL & JDBC (mysql-connector-j)
- Arsitektur & Pola Desain: DAO Pattern, Factory Pattern (DAOFactory), Strategy/Comparator (UrutNama, UrutHarga), dan MVC GUI
- Kontrol Versi: Git & GitHub

## 4. Cara Memasang
1. Clone atau unduh repositori ini ke komputer lokal.
2. Jalankan layanan MySQL (misalnya melalui XAMPP) dan buat database sesuai konfigurasi pada kelas basisdata.KoneksiDB.
3. Pastikan pustaka mysql-connector-j sudah terpasang pada Libraries proyek di NetBeans.

## 5. Cara Menjalankan
- Melalui Berkas JAR:

    java -jar dist/UAS_SOTO_2505181009.jar

- Melalui Apache NetBeans IDE:
  1. Pilih File -> Open Project, lalu arahkan ke folder UAS_SOTO_2505181009.
  2. Pastikan layanan MySQL sudah aktif.
  3. Klik kanan proyek lalu pilih Run (F6).

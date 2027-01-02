# TUBES_LaundryPasundan

Proyek Akhir IF21W0508 Praktikum Pemrograman II
Studi kasus SK-04: Laundry Kiloan (Laundry Pasundan)

## Anggota Kelompok

| Nama                       | NIM         | Tugas                                       | Branch                  |
| -------------------------- | ----------- | ------------------------------------------- | ----------------------- |
| [Ananda Meysa Syabilla]    | [243040130] | Login, akun pelanggan, database, menu admin | fitur/login             |
| [Rizky Anugerah]           | [243040061]       | Data pelanggan dan layanan                  | fitur/pelanggan-layanan |
| [Nugraha Putra Juliansyah] | [243040036]       | Penerimaan cucian dan pembayaran            | fitur/transaksi         |
| [Lestari Vebrianti]        | [243040044] | Status, pengambilan, dan laporan            | fitur/status-laporan    |

## Deskripsi Kasus

Laundry Pasundan sering salah memberikan cucian kepada pelanggan dan tidak mengetahui jumlah cucian yang belum diambil. Aplikasi desktop ini mencatat penerimaan cucian,
pembayaran, proses pengerjaan, dan pengambilan.

- Peran: **Admin** menjalankan seluruh proses, **Pelanggan** hanya melihat status cuciannya.
- Layanan: **Reguler** dan **Ekspress** (kiloan).
- Pembayaran hanya di muka.
- Alur status: Diterima, Dicuci, Disetrika, Siap, Diambil.
- Akun pelanggan dibuat otomatis saat admin menambah pelanggan.

## Versi Tools

| Tool                    | Versi        |
| ----------------------- | ------------ |
| JDK                     | [25.0.5.0.3] |
| VS Code                 | [1.151.1]    |
| Extension Pack for Java | [0.31.2]     |
| Laragon                 | [6.0]        |
| MySQL                   | [8.0.30]     |
| MySQL Connector/J       | [26.10.0]    |

## Cara Menjalankan

1. Jalankan Laragon (**Start All**).
2. Impor `database/laundry_pasundan.sql` lewat HeidiSQL.
3. Salin `db.properties.example` menjadi `db.properties`, lalu sesuaikan user dan password.
4. Buka folder proyek di VS Code.
5. Jalankan `src/laundry/Main.java`.
   
   
# Tutorial lengkap: dari nol sampai jalan
1. Pasang JDK 17+, VS Code dengan Extension Pack for Java, Laragon, dan Git di semua laptop. Pakai versi JDK yang sama.
2. Clone repository, lalu di VS Code pilih File → Open Folder dan buka folder TUBES_LaundryPasundan.
3. Nyalakan Laragon (Start All), lalu jalankan database/laundry_pasundan.sql.
4. Salin db.properties.example menjadi db.properties di folder utama.
5. Membuat file: klik kanan folder paket (misalnya src/laundry/dao) → New File, beri nama persis seperti di panduan dengan akhiran .java.
6. Simpan (Ctrl+S), lalu buka Main.java dan klik Run. Sebelum Main.java ada, cukup pastikan tab Problems (Ctrl+Shift+M) tidak punya error.
7. Commit sesuai kotak di bawah kode, push, buat Pull Request, dan merge.

## Akun Uji

| Peran     | Username | Password |
| --------- | -------- | -------- |
| Admin     | admin    | 089      |
| Pelanggan | budi1    | 123456   |

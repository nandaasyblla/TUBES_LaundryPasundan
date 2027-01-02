# Hasil Uji Modul Status Cucian dan Laporan (Lestaris)

**Tanggal uji:** 29 Desember 2026 dan 2 Januari 2027  
**Penguji:** Lestari

| No  | Kasus                           | Input                              | Harapan                               | Hasil nyata                                                  | Status |
| --- | ------------------------------- | ---------------------------------- | ------------------------------------- | ------------------------------------------------------------ | ------ |
| 1   | Daftar proses pengerjaan        | Membuka form proses                | Cucian yang belum selesai ditampilkan | LP-0001 atas nama Budi Santoso tampil dengan status DITERIMA | Lulus  |
| 2   | Urutan status                   | LP-0001, tombol Lanjut             | Status maju bertahap sampai SIAP      | Status maju bertahap, lalu LP-0001 keluar dari daftar proses | Lulus  |
| 3   | Pengambilan cucian              | Cucian berstatus SIAP              | Status menjadi DIAMBIL                | LP-0001 hilang dari daftar pengambilan dan berstatus DIAMBIL | Lulus  |
| 4   | Laporan per rentang tanggal     | 2026-12-01 s.d. 2027-01-02         | Transaksi dalam rentang ditampilkan   | LP-0001 tampil, jumlah transaksi 1, total Rp21000.00         | Lulus  |
| 5   | Rentang tanggal tanpa transaksi | 2027-01-01 s.d. 2027-01-02         | Tidak ada data yang ditampilkan       | Tabel kosong dan jumlah transaksi 0                          | Lulus  |
| 6   | Tanggal terbalik                | Dari 2027-01-02, Sampai 2026-12-01 | Sistem menolak dan menampilkan pesan  | Muncul pesan tanggal akhir sebelum tanggal awal              | Lulus  |
| 7   | Cetak laporan                   | Tombol Cetak                       | Laporan tercetak ke PDF               | PDF tersimpan berisi data laporan dan total                  | Lulus  |

## Bukti

![Total laporan](bukti/04_total.png)

## Kesimpulan

Fitur proses pengerjaan, pengambilan cucian, laporan pendapatan, validasi tanggal, dan cetak laporan berjalan sesuai hasil yang diharapkan.

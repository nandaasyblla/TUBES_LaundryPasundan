# Hasil Uji Modul Pelanggan dan Layanan (Rizki Anugerah)

**Tanggal uji:** 1 Januari 2027  
**Penguji:** Rizki Anugerah

| No | Kasus | Input | Harapan | Hasil nyata | Status |
|---|---|---|---|---|---|
| 1 | Pencarian pelanggan | Kata kunci: budi | Data pelanggan Budi ditampilkan | Data Budi Santoso berhasil ditampilkan | Lulus |
| 2 | Pencarian tidak ditemukan | Kata kunci: zzz | Tidak ada data yang ditampilkan | Tabel tidak menampilkan data pelanggan | Lulus |
| 3 | Nomor telepon tidak valid | 123 | Sistem menolak data dan menampilkan pesan validasi | Pesan validasi nomor telepon muncul | Lulus |
| 4 | Data pelanggan kosong | Nama, telepon, atau alamat kosong | Sistem menolak data | Pesan semua data wajib diisi muncul | Lulus |
| 5 | Nomor telepon duplikat | Nomor telepon milik pelanggan lain | Sistem menolak perubahan dan menampilkan pesan duplikat | Pesan nomor telepon sudah dipakai pelanggan lain muncul | Lulus |
| 6 | Ubah data pelanggan | Mengubah alamat pelanggan | Data berhasil diperbarui dan tersimpan | Perubahan alamat berhasil disimpan dan tetap tampil setelah form dibuka kembali | Lulus |
| 7 | Ubah harga layanan menjadi 0 | 0 | Sistem menolak harga yang tidak valid | Harga ditolak oleh sistem | Lulus |

## Kesimpulan

Berdasarkan pengujian yang dilakukan, fitur pengelolaan layanan dan pelanggan berjalan sesuai hasil yang diharapkan. Fitur pencarian, validasi, perubahan data pelanggan, dan penanganan nomor telepon duplikat berhasil diuji.
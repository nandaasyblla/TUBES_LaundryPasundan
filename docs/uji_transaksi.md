# Hasil Uji Modul Transaksi (Anggota 3)

Tanggal uji: 30 Desember 2026
Penguji: Nugraha Putra Juliansyah

| No | Kasus | Input | Harapan | Hasil nyata | Status |
|----|-------|-------|---------|-------------|--------|
| 1 | Ekspres 2 kg | Berat 2, bayar 50000 | Total Rp29000, kembali Rp21000, tersimpan | Nota: LP-20261230-060554 | Lulus |
| 2 | Uang kurang | Berat 2, bayar 10000 | Ditolak: pembayaran harus lunas | Notif: pembayaran harus lunas dimuka muncul | Lulus |
| 3 | Berat nol | Berat 0, bayar 50000 | Ditolak | Notif: berat harus lebih dari 0 muncul  | Lulus |
| 4 | Berat lebih dari 100 | Berat 101, bayar 5000000 | Ditolak | Notif: Berat maksimal 100 kg dengan 2 angka desimal muncul | Lulus |
| 5 | Desimal berlebih | Berat 1.555, bayar 50000 | Ditolak | Notif: Berat maksimal 100 kg dengan 2 angka desimal muncul | Lulus |
| 6 | Input huruf | Berat abc, bayar 50000 | Ditolak: harus angka | Notif: berat dan uang bayar harus angka muncul | Lulus |
| 7 | Cetak nota | Klik Cetak setelah simpan | Dialog printer terbuka | Dialog printer terbuka | Lulus |
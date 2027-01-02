# Kasus	| Input	| Harapan
1. Login admin | admin / 089 | Menu admin terbuka | berhasil
2. Password salah | admin / 123	 | Pesan salah | berhasil
3. Field kosong	| (kosong)	| Pesan wajib diisi | berhasil
4. SQL injection |	' OR '1'='1	| Login ditolak | berhasil
5. Login pelanggan | budi1 / 123456	| Hanya status cuciannya | berhasil
6. Akun otomatis | Tambah pelanggan baru | Akun tampil dan bisa login | berhasil
7. Telepon ganda | Nomor yang sama | Ditolak, tidak ada data setengah jadi | berhasil

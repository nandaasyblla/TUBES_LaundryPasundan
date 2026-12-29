package laundry.model;

public class Pelanggan {
    private final String nama;
    private final String noTelp;
    private final String alamat;

    public Pelanggan(String nama, String noTelp, String alamat) {
        if (nama.isBlank() || noTelp.isBlank() || alamat.isBlank()) {
            throw new IllegalArgumentException("Semua data wajib diisi.");
        }
        if (!noTelp.trim().matches("08\\d{8,11}")) {
            throw new IllegalArgumentException("Nomor telepon harus 10-13 digit, diawali 08.");
        }
        if (nama.trim().length() > 100 || alamat.trim().length() > 255) {
            throw new IllegalArgumentException("Nama atau alamat terlalu panjang.");
        }
        this.nama = nama.trim();
        this.noTelp = noTelp.trim();
        this.alamat = alamat.trim();
    }
    public String getNama() { return nama; }
    public String getNoTelp() { return noTelp; }
    public String getAlamat() { return alamat; }
}
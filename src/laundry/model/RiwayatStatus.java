package laundry.model;

import java.time.LocalDateTime;

public class RiwayatStatus {
    private final int idTransaksi;
    private final int idAdmin;
    private final StatusCucian status;
    private final LocalDateTime waktu;

    public RiwayatStatus(int idTransaksi, int idAdmin, StatusCucian status, LocalDateTime waktu) {
        this.idTransaksi = idTransaksi;
        this.idAdmin = idAdmin;
        this.status = status;
        this.waktu = waktu;
    }
    public int getIdTransaksi() { return idTransaksi; }
    public int getIdAdmin() { return idAdmin; }
    public StatusCucian getStatus() { return status; }
    public LocalDateTime getWaktu() { return waktu; }
}
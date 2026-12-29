package laundry.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import laundry.model.*;
import laundry.util.Koneksi;

public class StatusDaoImpl implements StatusDao {
    @Override
    public List<Object[]> daftar(boolean hanyaSiap) throws SQLException {
        String sql = "SELECT t.id_transaksi, t.no_nota, p.nama, t.status FROM transaksi t "
                + "JOIN pelanggan p ON p.id_pelanggan = t.id_pelanggan WHERE t.status "
                + (hanyaSiap ? "= 'SIAP'" : "IN ('DITERIMA','DICUCI','DISETRIKA')")
                + " ORDER BY t.tgl_masuk";
        List<Object[]> hasil = new ArrayList<>();
        try (Connection c = Koneksi.buka(); PreparedStatement ps = c.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                hasil.add(new Object[]{rs.getInt(1), rs.getString(2),
                    rs.getString(3), StatusCucian.valueOf(rs.getString(4))});
            }
        }
        return hasil;
    }

    @Override
    public List<RiwayatStatus> riwayat(int idTransaksi) throws SQLException {
        List<RiwayatStatus> hasil = new ArrayList<>();
        try (Connection c = Koneksi.buka(); PreparedStatement ps = c.prepareStatement(
                "SELECT id_admin, status, waktu FROM riwayat_status "
                + "WHERE id_transaksi = ? ORDER BY id_riwayat")) {
            ps.setInt(1, idTransaksi);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(new RiwayatStatus(idTransaksi, rs.getInt(1),
                            StatusCucian.valueOf(rs.getString(2)),
                            rs.getTimestamp(3).toLocalDateTime()));
                }
            }
        }
        return hasil;
    }
        @Override
    public void majukan(int idTransaksi, StatusCucian dari, int idAdmin) throws SQLException {
        StatusCucian ke = dari.berikutnya();
        if (ke == null) throw new IllegalStateException("Cucian sudah diambil.");
        try (Connection c = Koneksi.buka()) {
            c.setAutoCommit(false);
            try (PreparedStatement ubah = c.prepareStatement(
                    "UPDATE transaksi SET status = ?, "
                    + "tgl_ambil = IF(? = 'DIAMBIL', NOW(), NULL) "
                    + "WHERE id_transaksi = ? AND status = ? AND dibayar >= total");
                    PreparedStatement catat = c.prepareStatement(
                    "INSERT INTO riwayat_status (id_transaksi, status, id_admin) VALUES (?,?,?)")) {
                ubah.setString(1, ke.name());
                ubah.setString(2, ke.name());
                ubah.setInt(3, idTransaksi);
                ubah.setString(4, dari.name());
                if (ubah.executeUpdate() != 1) {
                    throw new IllegalStateException("Status sudah berubah. Muat ulang data.");
                }
                catat.setInt(1, idTransaksi);
                catat.setString(2, ke.name());
                catat.setInt(3, idAdmin);
                catat.executeUpdate();
                c.commit();
            } catch (SQLException | RuntimeException e) {
                c.rollback();
                throw e;
            }
        }
    }
}
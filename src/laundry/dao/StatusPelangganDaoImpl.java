package laundry.dao;

import java.sql.*;
import java.util.*;
import laundry.util.Koneksi;

public class StatusPelangganDaoImpl implements StatusPelangganDao {
    @Override
    public List<Object[]> cariByPengguna(int idPengguna) throws SQLException {
        String sql = "SELECT t.no_nota, l.jenis, t.berat, t.total, t.status, t.tgl_masuk "
                + "FROM transaksi t "
                + "JOIN pelanggan p ON p.id_pelanggan = t.id_pelanggan "
                + "JOIN layanan l ON l.id_layanan = t.id_layanan "
                + "WHERE p.id_pengguna = ? ORDER BY t.tgl_masuk DESC";
        List<Object[]> hasil = new ArrayList<>();
        try (Connection c = Koneksi.buka(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, idPengguna);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(new Object[]{rs.getString(1), rs.getString(2), rs.getBigDecimal(3),
                        rs.getBigDecimal(4), rs.getString(5), rs.getTimestamp(6)});
                }
            }
        }
        return hasil;
    }
}
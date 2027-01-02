package laundry.dao;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import laundry.util.Koneksi;

public class LaporanDaoImpl implements LaporanDao {
    @Override
    public List<Object[]> pendapatan(LocalDate dari, LocalDate sampai) throws SQLException {
        String sql = "SELECT t.no_nota, t.tgl_bayar, p.nama, l.jenis, t.total "
                + "FROM transaksi t "
                + "JOIN pelanggan p ON p.id_pelanggan = t.id_pelanggan "
                + "JOIN layanan l ON l.id_layanan = t.id_layanan "
                + "WHERE t.tgl_bayar >= ? AND t.tgl_bayar < ? ORDER BY t.tgl_bayar";
        List<Object[]> hasil = new ArrayList<>();
        try (Connection c = Koneksi.buka(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setTimestamp(1, Timestamp.valueOf(dari.atStartOfDay()));
            ps.setTimestamp(2, Timestamp.valueOf(sampai.plusDays(1).atStartOfDay()));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(new Object[]{rs.getString(1), rs.getTimestamp(2),
                        rs.getString(3), rs.getString(4), rs.getBigDecimal(5)});
                }
            }
        }
        return hasil;
    }
}
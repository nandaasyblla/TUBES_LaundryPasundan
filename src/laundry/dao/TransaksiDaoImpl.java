// dao/TransaksiDaoImpl.java
package laundry.dao;

import java.sql.*;
import laundry.model.Transaksi;
import laundry.util.Koneksi;

public class TransaksiDaoImpl implements TransaksiDao {
    @Override
    public void simpan(Transaksi t) throws SQLException {
        String sql = "INSERT INTO transaksi (no_nota, id_pelanggan, id_layanan, id_admin, "
                + "berat, harga_per_kg, total, dibayar) VALUES (?,?,?,?,?,?,?,?)";
        try (Connection c = Koneksi.buka()) {
            c.setAutoCommit(false);
            try (PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                    PreparedStatement riwayat = c.prepareStatement(
                            "INSERT INTO riwayat_status (id_transaksi, status, id_admin) "
                            + "VALUES (?, 'DITERIMA', ?)")) {
                ps.setString(1, t.getNoNota());
                ps.setInt(2, t.getIdPelanggan());
                ps.setInt(3, t.getLayanan().getId());
                ps.setInt(4, t.getIdAdmin());
                ps.setBigDecimal(5, t.getBerat());
                ps.setBigDecimal(6, t.getLayanan().getHargaPerKg());
                ps.setBigDecimal(7, t.getTotal());
                ps.setBigDecimal(8, t.getDibayar());
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    rs.next();
                    riwayat.setInt(1, rs.getInt(1));
                }
                riwayat.setInt(2, t.getIdAdmin());
                riwayat.executeUpdate();
                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }
}
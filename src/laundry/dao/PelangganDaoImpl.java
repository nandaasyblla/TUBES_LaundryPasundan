package laundry.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;
import laundry.model.Pelanggan;
import laundry.util.Koneksi;

public class PelangganDaoImpl implements PelangganDao {

    @Override
    public List<Object[]> daftar(String kunci) throws SQLException {
        String sql = "SELECT id_pelanggan, nama, no_telp, alamat FROM pelanggan "
                + "WHERE nama LIKE ? OR no_telp LIKE ? ORDER BY nama";
        List<Object[]> hasil = new ArrayList<>();

        try (Connection c = Koneksi.buka();
                PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, "%" + kunci + "%");
            ps.setString(2, "%" + kunci + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(new Object[] {
                            rs.getInt(1),
                            rs.getString(2),
                            rs.getString(3),
                            rs.getString(4)
                    });
                }
            }
        }

        return hasil;
    }

    @Override
    public void ubah(int id, Pelanggan p) throws SQLException {
        try (Connection c = Koneksi.buka();
                PreparedStatement ps = c.prepareStatement(
                        "UPDATE pelanggan SET nama = ?, no_telp = ?, alamat = ? WHERE id_pelanggan = ?")) {

            ps.setString(1, p.getNama());
            ps.setString(2, p.getNoTelp());
            ps.setString(3, p.getAlamat());
            ps.setInt(4, id);
            try {
                ps.executeUpdate();
            } catch (SQLIntegrityConstraintViolationException e) {
                throw new IllegalStateException("Nomor telepon sudah dipakai pelanggan lain.");
            }
        }
    }
}
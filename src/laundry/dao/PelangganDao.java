package laundry.dao;

import java.sql.SQLException;
import java.util.List;
import laundry.model.Pelanggan;

public interface PelangganDao {
    List<Object[]> daftar(String kunci) throws SQLException;

    void ubah(int id, Pelanggan p) throws SQLException;
}
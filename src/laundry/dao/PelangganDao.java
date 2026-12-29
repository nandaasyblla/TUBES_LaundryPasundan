package laundry.dao;

import java.sql.SQLException;
import laundry.model.*;
import java.util.List;


public interface PelangganDao {
    AkunBaru tambahDenganAkun(Pelanggan p) throws SQLException;
    List<Object[]> daftar(String kunci) throws SQLException;
}


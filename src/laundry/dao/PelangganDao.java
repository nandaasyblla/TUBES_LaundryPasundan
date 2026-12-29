package laundry.dao;

import java.sql.SQLException;
fitur/login
import laundry.model.*;
import java.util.List;


public interface PelangganDao {
    AkunBaru tambahDenganAkun(Pelanggan p) throws SQLException;
    List<Object[]> daftar(String kunci) throws SQLException;
}

import java.util.List;

public interface PelangganDao {
    List<Object[]> daftar(String kunci) throws SQLException;
}
main

package laundry.dao;

import java.sql.SQLException;
import java.util.List;

public interface PelangganDao {
    List<Object[]> daftar(String kunci) throws SQLException;
}

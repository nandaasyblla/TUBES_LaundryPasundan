package laundry.dao;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public interface LaporanDao {
    List<Object[]> pendapatan(LocalDate dari, LocalDate sampai) throws SQLException;
}
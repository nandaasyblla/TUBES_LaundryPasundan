package laundry.dao;

import java.sql.SQLException;
import java.util.List;

public interface StatusPelangganDao {
    List<Object[]> cariByPengguna(int idPengguna) throws SQLException;
}
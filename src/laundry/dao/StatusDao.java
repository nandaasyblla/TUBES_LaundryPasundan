package laundry.dao;

import java.sql.SQLException;
import java.util.List;
import laundry.model.*;

public interface StatusDao {
    List<Object[]> daftar(boolean hanyaSiap) throws SQLException;
    List<RiwayatStatus> riwayat(int idTransaksi) throws SQLException;
    void majukan(int idTransaksi, StatusCucian dari, int idAdmin) throws SQLException;
}
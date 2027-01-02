package laundry.view;

import java.awt.BorderLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import laundry.dao.*;
import laundry.model.*;

public class PengambilanForm extends JDialog {
    private final DefaultTableModel model = Tugas.tabel("ID", "Nota", "Pelanggan", "Status");
    private final JTable tabel = new JTable(model);
    private final StatusDao dao = new StatusDaoImpl();

    public PengambilanForm(JFrame induk, Pengguna admin) {
        super(induk, "Pengambilan Cucian", true);
        JButton btn = new JButton("Serahkan ke Pelanggan");
        btn.addActionListener(e -> {
            int i = tabel.getSelectedRow();
            if (i < 0) return;
            int id = (int) model.getValueAt(i, 0);
            Tugas.jalankan(this, () -> {
                dao.majukan(id, StatusCucian.SIAP, admin.getId());
                return null;
            }, x -> muat());
        });
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(btn, BorderLayout.SOUTH);
        setSize(600, 350);
        setLocationRelativeTo(induk);
        muat();
    }

    private void muat() {
        Tugas.jalankan(this, () -> dao.daftar(true), (List<Object[]> data) -> {
            model.setRowCount(0);
            for (Object[] b : data) model.addRow(b);
        });
    }
}
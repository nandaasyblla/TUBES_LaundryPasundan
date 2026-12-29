package laundry.view;

import java.awt.BorderLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import laundry.dao.*;
import laundry.model.*;

public class ProsesForm extends JDialog {
    private final DefaultTableModel model = Tugas.tabel("ID", "Nota", "Pelanggan", "Status");
    private final JTable tabel = new JTable(model);
    private final StatusDao dao = new StatusDaoImpl();

    public ProsesForm(JFrame induk, Pengguna admin) {
        super(induk, "Proses Pengerjaan", true);
        JButton btnMaju = new JButton("Lanjut ke Status Berikutnya");
        JButton btnRiwayat = new JButton("Riwayat");
        btnMaju.addActionListener(e -> {
            int i = tabel.getSelectedRow();
            if (i < 0) return;
            int id = (int) model.getValueAt(i, 0);
            StatusCucian dari = (StatusCucian) model.getValueAt(i, 3);
            Tugas.jalankan(this, () -> {
                dao.majukan(id, dari, admin.getId());
                return null;
            }, x -> muat());
        });
        btnRiwayat.addActionListener(e -> {
            int i = tabel.getSelectedRow();
            if (i < 0) return;
            int id = (int) model.getValueAt(i, 0);
            Tugas.jalankan(this, () -> dao.riwayat(id), (List<RiwayatStatus> data) -> {
                StringBuilder teks = new StringBuilder();
                for (RiwayatStatus r : data) {
                    teks.append(r.getStatus()).append(" - ").append(r.getWaktu()).append('\n');
                }
                JOptionPane.showMessageDialog(this, teks.toString());
            });
        });
        JPanel bawah = new JPanel();
        bawah.add(btnMaju);
        bawah.add(btnRiwayat);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);
        setSize(600, 350);
        setLocationRelativeTo(induk);
        muat();
    }

    private void muat() {
        Tugas.jalankan(this, () -> dao.daftar(false), (List<Object[]> data) -> {
            model.setRowCount(0);
            for (Object[] b : data) model.addRow(b);
        });
    }
}
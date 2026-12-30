package laundry.view;

import java.awt.BorderLayout;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import laundry.dao.*;
import laundry.model.Pelanggan;

public class DataPelangganForm extends JDialog {
    private final DefaultTableModel model = Tugas.tabel("ID", "Nama", "Telepon", "Alamat");
    private final JTable tabel = new JTable(model);
    private final PelangganDao dao = new PelangganDaoImpl();

    public DataPelangganForm(JFrame induk) {
        super(induk, "Data Pelanggan", true);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        setSize(700, 350);
        setLocationRelativeTo(induk);
        pasangPencarian();
        pasangUbah();
        muat("");
    }

    private void muat(String kunci) {
        Tugas.jalankan(this, () -> dao.daftar(kunci), (List<Object[]> data) -> {
            model.setRowCount(0);
            for (Object[] b : data)
                model.addRow(b);
        });
    }

    private void pasangPencarian() {
        JTextField txtCari = new JTextField(20);
        JButton btnCari = new JButton("Cari");
        btnCari.addActionListener(e -> muat(txtCari.getText().trim()));
        JPanel atas = new JPanel();
        atas.add(txtCari);
        atas.add(btnCari);
        add(atas, BorderLayout.NORTH);
    }

    private void pasangUbah() {
        JButton btnUbah = new JButton("Ubah");
        btnUbah.addActionListener(e -> {
            int i = tabel.getSelectedRow();
            if (i < 0)
                return;

            int id = (int) model.getValueAt(i, 0);
            JTextField nama = new JTextField((String) model.getValueAt(i, 1));
            JTextField telp = new JTextField((String) model.getValueAt(i, 2));
            JTextField alamat = new JTextField((String) model.getValueAt(i, 3));

            Object[] isi = { "Nama", nama, "Telepon", telp, "Alamat", alamat };

            if (JOptionPane.showConfirmDialog(this, isi, "Ubah Pelanggan",
                    JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION)
                return;

            try {
                Pelanggan p = new Pelanggan(nama.getText(), telp.getText(), alamat.getText());
                Tugas.jalankan(this, () -> {
                    dao.ubah(id, p);
                    return null;
                }, x -> muat(""));
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        add(btnUbah, BorderLayout.SOUTH);
    }
}
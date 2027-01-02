package laundry.view;

import java.awt.*;
import java.util.List;
import java.util.concurrent.ExecutionException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import laundry.dao.*;
import laundry.model.Pengguna;

public class PelangganFrame extends JFrame {
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"No Nota", "Layanan", "Berat", "Total", "Status", "Tanggal Masuk"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final StatusPelangganDao dao = new StatusPelangganDaoImpl();
    private final Pengguna pengguna;

    public PelangganFrame(Pengguna pengguna) {
        super("Status Cucian - " + pengguna.getUsername());
        this.pengguna = pengguna;
        JButton btnMuat = new JButton("Muat Ulang");
        JButton btnKeluar = new JButton("Logout");
        btnMuat.addActionListener(e -> muat());
        btnKeluar.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        JPanel bawah = new JPanel();
        bawah.add(btnMuat);
        bawah.add(btnKeluar);
        add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);
        setSize(750, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        muat();
    }

    private void muat() {
        new SwingWorker<List<Object[]>, Void>() {
            @Override protected List<Object[]> doInBackground() throws Exception {
                return dao.cariByPengguna(pengguna.getId());
            }
            @Override protected void done() {
                try {
                    model.setRowCount(0);
                    for (Object[] baris : get()) model.addRow(baris);
                } catch (InterruptedException | ExecutionException ex) {
                    JOptionPane.showMessageDialog(PelangganFrame.this, "Gagal memuat status.");
                }
            }
        }.execute();
    }
}
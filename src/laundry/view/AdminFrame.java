package laundry.view;

import java.awt.GridLayout;
import javax.swing.*;
import laundry.model.Pengguna;

public class AdminFrame extends JFrame {
    public AdminFrame(Pengguna admin) {
        super("Laundry Pasundan - Admin " + admin.getUsername());
        JPanel p = new JPanel(new GridLayout(0, 1, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        tombol(p, "Tambah Pelanggan", () -> new TambahPelangganDialog(this).setVisible(true));
        tombol(p, "Data Pelanggan", () -> new DataPelangganForm(this).setVisible(true));
        tombol(p, "Harga Layanan", () -> new LayananForm(this).setVisible(true));
        tombol(p, "Penerimaan & Pembayaran", () -> new PenerimaanForm(this, admin).setVisible(true));
        tombol(p, "Proses Pengerjaan", () -> new ProsesForm(this, admin).setVisible(true));
        tombol(p, "Pengambilan", () -> new PengambilanForm(this, admin).setVisible(true));
     //   tombol(p, "Laporan", () -> new LaporanForm(this).setVisible(true));
        tombol(p, "Logout", () -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        add(p);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 430);
        setLocationRelativeTo(null);
    }

    private void tombol(JPanel p, String teks, Runnable aksi) {
        JButton b = new JButton(teks);
        b.addActionListener(e -> aksi.run());
        p.add(b);
    }
}
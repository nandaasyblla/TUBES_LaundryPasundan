package laundry.view;

import java.awt.BorderLayout;
import javax.swing.*;
import laundry.model.Pengguna;

public class AdminFrame extends JFrame {
    public AdminFrame(Pengguna admin) {
        super("Laundry Pasundan - Admin " + admin.getUsername());

        JButton btnTambah = new JButton("Tambah Pelanggan");
        btnTambah.addActionListener(e ->
                new TambahPelangganDialog(this).setVisible(true));
        add(btnTambah, BorderLayout.NORTH);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 300);
        setLocationRelativeTo(null);
    }
}
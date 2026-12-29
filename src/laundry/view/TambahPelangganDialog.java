package laundry.view;

import java.awt.*;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.concurrent.ExecutionException;
import javax.swing.*;
import laundry.dao.*;
import laundry.model.*;

public class TambahPelangganDialog extends JDialog {
    private final JTextField txtNama = new JTextField(20);
    private final JTextField txtTelp = new JTextField(20);
    private final JTextField txtAlamat = new JTextField(20);
    private final JButton btnSimpan = new JButton("Simpan");
    private final PelangganDao dao = new PelangganDaoImpl();

    public TambahPelangganDialog(JFrame induk) {
        super(induk, "Tambah Pelanggan", true);
        JPanel p = new JPanel(new GridLayout(4, 2, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        p.add(new JLabel("Nama"));
        p.add(txtNama);
        p.add(new JLabel("No. Telepon"));
        p.add(txtTelp);
        p.add(new JLabel("Alamat"));
        p.add(txtAlamat);
        p.add(new JLabel());
        p.add(btnSimpan);
        add(p);
        btnSimpan.addActionListener(e -> simpan());
        pack();
        setLocationRelativeTo(induk);
    }

    private void simpan() {
        Pelanggan baru;
        try {
            baru = new Pelanggan(txtNama.getText(), txtTelp.getText(), txtAlamat.getText());
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
            return;
        }
        btnSimpan.setEnabled(false);
        new SwingWorker<AkunBaru, Void>() {
            @Override protected AkunBaru doInBackground() throws Exception {
                return dao.tambahDenganAkun(baru);
            }
            @Override protected void done() {
                btnSimpan.setEnabled(true);
                try {
                    AkunBaru a = get();
                    JOptionPane.showMessageDialog(TambahPelangganDialog.this,
                            "Pelanggan tersimpan. Catat akun ini (tampil sekali saja):\nUsername: "
                            + a.getUsername() + "\nPassword: " + a.getPassword());
                    dispose();
                } catch (InterruptedException | ExecutionException ex) {
                    String pesan = ex.getCause() instanceof SQLIntegrityConstraintViolationException
                            ? "Nomor telepon atau username sudah terdaftar."
                            : "Gagal menyimpan data.";
                    JOptionPane.showMessageDialog(TambahPelangganDialog.this, pesan);
                }
            }
        }.execute();
    }
}
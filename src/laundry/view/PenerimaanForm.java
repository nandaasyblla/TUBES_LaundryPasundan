// view/PenerimaanForm.java
package laundry.view;

import java.awt.GridLayout;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.event.*;
import laundry.dao.*;
import laundry.model.*;
import laundry.util.NomorNota;

public class PenerimaanForm extends JDialog {
    private final JComboBox<String> cbPelanggan = new JComboBox<>();
    private final JComboBox<String> cbLayanan = new JComboBox<>();
    private final JTextField txtBerat = new JTextField();
    private final JTextField txtBayar = new JTextField();
    private final JLabel lblTotal = new JLabel("-");
    private final JLabel lblKembali = new JLabel("-");
    private final JButton btnSimpan = new JButton("Bayar & Simpan");
    private final List<Integer> idPelanggan = new ArrayList<>();
    private final List<Layanan> daftarLayanan = new ArrayList<>();
    private final TransaksiDao dao = new TransaksiDaoImpl();
    private final Pengguna admin;

    public PenerimaanForm(JFrame induk, Pengguna admin) {
        super(induk, "Penerimaan & Pembayaran", true);
        this.admin = admin;
        JPanel p = new JPanel(new GridLayout(0, 2, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        Object[] isi = {"Pelanggan", cbPelanggan, "Layanan", cbLayanan,
            "Berat (kg)", txtBerat, "Total", lblTotal,
            "Uang dibayar", txtBayar, "Kembalian", lblKembali, "", btnSimpan};
        for (Object o : isi) {
            p.add(o instanceof String ? new JLabel((String) o) : (JComponent) o);
        }
        add(p);
        setSize(460, 330);
        setLocationRelativeTo(induk);
        pasangHitung();
        btnSimpan.addActionListener(e -> simpan());
        muatPilihan();
    }

    private void muatPilihan() {
        PelangganDao pelangganDao = new PelangganDaoImpl();
        Tugas.jalankan(this, () -> pelangganDao.daftar(""), (List<Object[]> data) -> {
            for (Object[] b : data) {
                idPelanggan.add((Integer) b[0]);
                cbPelanggan.addItem(b[1] + " - " + b[2]);
            }
        });
        LayananDao layananDao = new LayananDaoImpl();
        Tugas.jalankan(this, () -> layananDao.semua(), (List<Layanan> data) -> {
            for (Layanan l : data) {
                daftarLayanan.add(l);
                cbLayanan.addItem(l.getNama() + " (Rp" + l.getHargaPerKg() + "/kg)");
            }
        });
    }
    
    private void pasangHitung() {
    DocumentListener pantau = new DocumentListener() {
        public void insertUpdate(DocumentEvent e) { hitung(); }
        public void removeUpdate(DocumentEvent e) { hitung(); }
        public void changedUpdate(DocumentEvent e) { hitung(); }
    };
    txtBerat.getDocument().addDocumentListener(pantau);
    txtBayar.getDocument().addDocumentListener(pantau);
    cbLayanan.addActionListener(e -> hitung());
}

private void hitung() {
    int i = cbLayanan.getSelectedIndex();
    if (i < 0 || i >= daftarLayanan.size()) return;
    try {
        BigDecimal berat = new BigDecimal(txtBerat.getText().trim().replace(',', '.'));
        BigDecimal total = daftarLayanan.get(i).hitungBiaya(berat);
        lblTotal.setText("Rp" + total.toPlainString());
        BigDecimal sisa = new BigDecimal(txtBayar.getText().trim()).subtract(total);
        lblKembali.setText(sisa.signum() < 0 ? "Uang kurang" : "Rp" + sisa.toPlainString());
    } catch (IllegalArgumentException e) {
        lblKembali.setText("-");
    }
    }

 private void simpan() {
    int p = cbPelanggan.getSelectedIndex();
    int l = cbLayanan.getSelectedIndex();
    if (p < 0 || l < 0) {
        JOptionPane.showMessageDialog(this, "Pilih pelanggan dan layanan.");
        return;
    }
    try {
        BigDecimal berat = new BigDecimal(txtBerat.getText().trim().replace(',', '.'));
        BigDecimal bayar = new BigDecimal(txtBayar.getText().trim());

        if (berat.scale() > 2 || berat.compareTo(new BigDecimal("100")) > 0) {
    throw new IllegalArgumentException("Berat maksimal 100 kg dengan 2 angka desimal.");
}
        Transaksi t = new Transaksi(NomorNota.baru(), idPelanggan.get(p),
                admin.getId(), daftarLayanan.get(l), berat, bayar);
        btnSimpan.setEnabled(false);
        Tugas.jalankan(this, () -> {
            dao.simpan(t);
            return t;
                    }, hasil -> {
                cetakNota(hasil);
                dispose();
            });
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Berat dan uang bayar harus angka.");
    } catch (IllegalArgumentException e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
}

private void cetakNota(Transaksi t) {
        JTextArea nota = new JTextArea("LAUNDRY PASUNDAN\nNota: " + t.getNoNota()
                + "\nPelanggan: " + cbPelanggan.getSelectedItem()
                + "\nLayanan: " + t.getLayanan().getNama()
                + "\nBerat: " + t.getBerat() + " kg"
                + "\nTotal: Rp" + t.getTotal().toPlainString()
                + "\nDibayar: Rp" + t.getDibayar().toPlainString()
                + "\nKembali: Rp" + t.getKembalian().toPlainString() + "\nLUNAS");
        nota.setEditable(false);
        Object[] pilihan = {"Cetak", "Tutup"};
        if (JOptionPane.showOptionDialog(this, nota, "Nota", JOptionPane.DEFAULT_OPTION,
                JOptionPane.PLAIN_MESSAGE, null, pilihan, pilihan[0]) == 0) {
            try {
                nota.print();
            } catch (java.awt.print.PrinterException e) {
                JOptionPane.showMessageDialog(this, "Gagal mencetak.");
            }
        }
    }
}
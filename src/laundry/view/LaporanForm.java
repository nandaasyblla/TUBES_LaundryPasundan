package laundry.view;

import java.awt.BorderLayout;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import laundry.dao.*;

public class LaporanForm extends JDialog {
    private final DefaultTableModel model =
            Tugas.tabel("Nota", "Tanggal Bayar", "Pelanggan", "Layanan", "Total");
    private final JTable tabel = new JTable(model);
    private final JTextField txtDari = new JTextField(LocalDate.now().withDayOfMonth(1).toString(), 10);
    private final JTextField txtSampai = new JTextField(LocalDate.now().toString(), 10);
    private final JLabel lblTotal = new JLabel("Total: -");
    private final JPanel bawah = new JPanel();
    private String periode = "";
    private final LaporanDao dao = new LaporanDaoImpl();

    public LaporanForm(JFrame induk) {
        super(induk, "Laporan Pendapatan", true);
        JButton btn = new JButton("Tampilkan");
        btn.addActionListener(e -> tampilkan());
        JPanel atas = new JPanel();
        atas.add(new JLabel("Dari (yyyy-mm-dd)"));
        atas.add(txtDari);
        atas.add(new JLabel("Sampai"));
        atas.add(txtSampai);
        atas.add(btn);
        bawah.add(lblTotal);
        add(atas, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);
        setSize(750, 400);
        pasangCetak();
        setLocationRelativeTo(induk);
    }

    private void tampilkan() {
        try {
            LocalDate dari = LocalDate.parse(txtDari.getText().trim());
            LocalDate sampai = LocalDate.parse(txtSampai.getText().trim());
            if (sampai.isBefore(dari)) {
                JOptionPane.showMessageDialog(this, "Tanggal akhir sebelum tanggal awal.");
                return;
            }
            Tugas.jalankan(this, () -> dao.pendapatan(dari, sampai), (List<Object[]> data) -> {
                model.setRowCount(0);
                BigDecimal jumlah = BigDecimal.ZERO;
                for (Object[] b : data) {
                    model.addRow(b);
                    jumlah = jumlah.add((BigDecimal) b[4]);
                }
                periode = dari + " s.d. " + sampai;
                lblTotal.setText("Jumlah transaksi: " + data.size()
                        + " | Total: Rp" + jumlah.toPlainString());
            });
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Format tanggal: 2027-01-31");
        }
    }
        private void pasangCetak() {
        JButton btn = new JButton("Cetak");
        btn.addActionListener(e -> {
            try {
                tabel.print(JTable.PrintMode.FIT_WIDTH,
                        new java.text.MessageFormat("Laporan Pendapatan " + periode),
                        new java.text.MessageFormat(lblTotal.getText()));
            } catch (java.awt.print.PrinterException ex) {
                JOptionPane.showMessageDialog(this, "Gagal mencetak.");
            }
        });
        bawah.add(btn);
    }
}
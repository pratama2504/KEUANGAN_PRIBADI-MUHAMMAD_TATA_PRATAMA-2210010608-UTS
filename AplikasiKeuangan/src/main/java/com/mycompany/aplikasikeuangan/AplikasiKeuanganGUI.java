package com.mycompany.aplikasikeuangan;

import com.mycompany.aplikasikeuangan.ManagerKeuangan;
import com.mycompany.aplikasikeuangan.Transaksi;
import com.mycompany.aplikasikeuangan.Transaksi.JenisTransaksi;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import javax.swing.table.DefaultTableCellRenderer;
import java.text.NumberFormat;
import java.util.Locale;

/**
 * GUI utama aplikasi menggunakan Java Swing.
 * Menampilkan daftar transaksi dan menyediakan input CRUD.
 */
public class AplikasiKeuanganGUI extends JFrame {

    private ManagerKeuangan manajer;
    private JTable table;
    private DefaultTableModel tableModel;

    // Komponen input
    private JTextField txtTanggal;
    private JComboBox<String> cbJenis;
    private JTextField txtJumlah;
    private JTextField txtDeskripsi;

    public AplikasiKeuanganGUI() {
        super("Aplikasi Keuangan Pribadi");

        manajer = new ManagerKeuangan();

        setLayout(new BorderLayout());
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel Input (Top)
        JPanel panelInput = new JPanel(new GridLayout(2, 4, 10, 10));
        txtTanggal = new JTextField("2025-01-01");
        cbJenis = new JComboBox<>(new String[]{"PEMASUKAN", "PENGELUARAN"});
        txtJumlah = new JTextField();
        txtDeskripsi = new JTextField();

        panelInput.add(new JLabel("Tanggal (YYYY-MM-DD):"));
        panelInput.add(new JLabel("Jenis:"));
        panelInput.add(new JLabel("Jumlah:"));
        panelInput.add(new JLabel("Deskripsi:"));

        panelInput.add(txtTanggal);
        panelInput.add(cbJenis);
        panelInput.add(txtJumlah);
        panelInput.add(txtDeskripsi);

        add(panelInput, BorderLayout.NORTH);

        // Tabel (Center)
        tableModel = new DefaultTableModel(new String[]{"Tanggal", "Jenis", "Jumlah", "Deskripsi"}, 0);
        table = new JTable(tableModel);

        // =============================
        // FORMAT RUPIAH UNTUK KOLOM JUMLAH
        // =============================
        DefaultTableCellRenderer rupiahRenderer = new DefaultTableCellRenderer() {
            private final NumberFormat formatter =
                    NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

            {
                formatter.setMaximumFractionDigits(0); // hilangkan desimal
            }

            @Override
            protected void setValue(Object value) {
                if (value instanceof Number) {
                    String formatted = formatter.format(((Number) value).doubleValue());
                    formatted = formatted.replace("Rp", "Rp "); // pastikan ada spasi
                    super.setValue(formatted);
                } else {
                    super.setValue(value);
                }
            }
        };

        // Kolom ke-2 = "Jumlah"
        table.getColumnModel().getColumn(2).setCellRenderer(rupiahRenderer);
        // =============================

        add(new JScrollPane(table), BorderLayout.CENTER);

        // Panel Tombol (Bottom)
        JPanel panelTombol = new JPanel(new FlowLayout());

        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");

        panelTombol.add(btnTambah);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);

        add(panelTombol, BorderLayout.SOUTH);

        // Listener
        btnTambah.addActionListener(e -> tambahTransaksi());
        btnUbah.addActionListener(e -> ubahTransaksi());
        btnHapus.addActionListener(e -> hapusTransaksi());
    }

    private void tambahTransaksi() {
        try {
            Transaksi t = new Transaksi(
                LocalDate.parse(txtTanggal.getText()),
                JenisTransaksi.valueOf(cbJenis.getSelectedItem().toString()),
                Double.parseDouble(txtJumlah.getText()),
                txtDeskripsi.getText()
            );

            manajer.tambahTransaksi(t);
            updateTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Input tidak valid!");
        }
    }

    private void ubahTransaksi() {
        int index = table.getSelectedRow();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin diubah!");
            return;
        }

        try {
            Transaksi t = new Transaksi(
                LocalDate.parse(txtTanggal.getText()),
                JenisTransaksi.valueOf(cbJenis.getSelectedItem().toString()),
                Double.parseDouble(txtJumlah.getText()),
                txtDeskripsi.getText()
            );

            manajer.ubahTransaksi(index, t);
            updateTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Input tidak valid!");
        }
    }

    private void hapusTransaksi() {
        int index = table.getSelectedRow();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus!");
            return;
        }

        manajer.hapusTransaksi(index);
        updateTable();
    }

    private void updateTable() {
        tableModel.setRowCount(0);

        for (Transaksi t : manajer.getSemuaTransaksi()) {
            tableModel.addRow(new Object[]{
                    t.getTanggal(),
                    t.getJenis(),
                    t.getJumlah(),
                    t.getDeskripsi()
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AplikasiKeuanganGUI().setVisible(true);
        });
    }
}

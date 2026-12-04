/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import java.awt.*;
import javax.swing.*;
import model.*;

public class DialogProduk extends JDialog {
    private final JTextField isiKode = new JTextField(12);
    private final JTextField isiNama = new JTextField(24);
    private final JTextField isiHarga = new JTextField(10);
    private final JComboBox<String> pilihJenis = new JComboBox<>(
            new String[]{"Top-Up Game", "Langganan"});
    private final JLabel labelExtra1 = new JLabel("Nama game");
    private final JTextField isiExtra1 = new JTextField(16);
    private final JLabel labelExtra2 = new JLabel("Jumlah item");
    private final JTextField isiExtra2 = new JTextField(6);
    private transient Produk hasil;

    public DialogProduk(JendelaUtama induk) {
        super(induk, "Tambah Produk", true);
        susunTampilan();
        pack();
        setLocationRelativeTo(induk);
    }

    // mode Ubah: form diisi dari produk terpilih
    public DialogProduk(JendelaUtama induk, Produk p) {
        this(induk);
        setTitle("Ubah Produk");
        isiKode.setText(p.getKode());
        isiKode.setEditable(false);
        isiNama.setText(p.getNama());
        isiHarga.setText(String.valueOf(p.getHarga()));
        if (p instanceof TopUpGame) {
            TopUpGame t = (TopUpGame) p;
            pilihJenis.setSelectedItem("Top-Up Game");
            isiExtra1.setText(t.getNamaGame());
            isiExtra2.setText(String.valueOf(t.getJumlahItem()));
        } else if (p instanceof LanggananDigital) {
            pilihJenis.setSelectedItem("Langganan");
            isiExtra1.setText(String.valueOf(((LanggananDigital) p).getDurasiBulan()));
        }
        pilihJenis.setEnabled(false);
        pack();
    }

    private void susunTampilan() {
        JPanel isi = new JPanel(new GridLayout(0, 2, 8, 8));
        isi.setBorder(BorderFactory.createEmptyBorder(16, 16, 8, 16));
        isi.add(new JLabel("Kode produk"));
        isi.add(isiKode);
        isi.add(new JLabel("Nama produk"));
        isi.add(isiNama);
        isi.add(new JLabel("Harga"));
        isi.add(isiHarga);
        isi.add(new JLabel("Jenis"));
        isi.add(pilihJenis);
        isi.add(labelExtra1);
        isi.add(isiExtra1);
        isi.add(labelExtra2);
        isi.add(isiExtra2);

        pilihJenis.addActionListener(e -> sesuaikanForm());

        JButton simpan = new JButton("Simpan");
        JButton batal = new JButton("Batal");
        simpan.addActionListener(e -> prosesSimpan());
        batal.addActionListener(e -> dispose());

        JPanel bawah = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        bawah.add(batal);
        bawah.add(simpan);

        setLayout(new BorderLayout());
        add(isi, BorderLayout.CENTER);
        add(bawah, BorderLayout.SOUTH);
    }

    private void sesuaikanForm() {
        boolean topUp = "Top-Up Game".equals(pilihJenis.getSelectedItem());
        labelExtra1.setText(topUp ? "Nama game" : "Durasi (bulan)");
        labelExtra2.setText(topUp ? "Jumlah item" : "(tidak dipakai)");
        isiExtra2.setEnabled(topUp);
    }

    // view hanya mengumpulkan masukan; validasi isi dilakukan controller
    private void prosesSimpan() {
        try {
            hasil = bentukProduk();
            dispose();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Harga, jumlah item, atau durasi harus berupa angka.",
                    "Masukan tidak valid", JOptionPane.WARNING_MESSAGE);
        }
    }

    private Produk bentukProduk() {
        String kode = isiKode.getText().trim();
        String nama = isiNama.getText().trim();
        long harga = Long.parseLong(isiHarga.getText().trim());
        if ("Top-Up Game".equals(pilihJenis.getSelectedItem())) {
            return new TopUpGame(kode, nama, harga, isiExtra1.getText().trim(),
                    Integer.parseInt(isiExtra2.getText().trim()));
        }
        return new LanggananDigital(kode, nama, harga,
                Integer.parseInt(isiExtra1.getText().trim()));
    }

    public Produk getHasil() { return hasil; }
}
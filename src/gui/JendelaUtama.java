/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.*;
import model.Produk;

public class JendelaUtama extends JFrame {
    private final transient KontrolProduk kontrol;
    private final ModelTabelProduk modelTabel = new ModelTabelProduk();
    private final JTable tabel = new JTable(modelTabel);
    private final JTextField isiCari = new JTextField(18);
    private final JLabel labelStatus = new JLabel(" ");

    public JendelaUtama(KontrolProduk kontrol) {
        super("Sistem Informasi Layanan Top-Up Game dan Langganan Digital");
        this.kontrol = kontrol;
        susunTampilan();
        muatData();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 520);
        setLocationRelativeTo(null);
    }

    private void susunTampilan() {
        JButton cari = new JButton("Cari");
        JButton tambah = new JButton("Tambah");
        JButton ubah = new JButton("Ubah");
        JButton hapus = new JButton("Hapus");
        JButton muat = new JButton("Muat Ulang");

        cari.addActionListener(e -> aksiCari());
        tambah.addActionListener(e -> aksiTambah());
        ubah.addActionListener(e -> aksiUbah());
        hapus.addActionListener(e -> aksiHapus());
        muat.addActionListener(e -> muatData());
        isiCari.addActionListener(e -> aksiCari());

        JPanel atas = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        atas.add(new JLabel("Cari"));
        atas.add(isiCari);
        atas.add(cari);
        atas.add(tambah);
        atas.add(ubah);
        atas.add(hapus);
        atas.add(muat);

        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setRowHeight(24);

        setLayout(new BorderLayout());
        add(atas, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(labelStatus, BorderLayout.SOUTH);
    }

    // [Atribusi AI] Pemuatan data dipindah ke SwingWorker agar jendela tidak membeku
    private void muatData() {
        labelStatus.setText("Memuat data...");
        new SwingWorker<List<Produk>, Void>() {
            @Override
            protected List<Produk> doInBackground() throws Exception {
                kontrol.muat();
                return kontrol.daftar();
            }

            @Override
            protected void done() {
                try {
                    modelTabel.muat(get());
                    perbaruiStatus();
                } catch (Exception e) {
                    labelStatus.setText("Gagal memuat data: " + e.getMessage());
                }
            }
        }.execute();
    }

    private void aksiCari() {
        modelTabel.muat(kontrol.cari(isiCari.getText()));
    }

    // [Atribusi AI] View hanya meneruskan isian; pembuatan objek dilakukan controller
    private void aksiTambah() {
        DialogProduk dialog = new DialogProduk(this);
        dialog.setVisible(true);
        if (!dialog.isDisimpan()) { return; }
        try {
            Produk baru = kontrol.buatProduk(dialog.getJenis(), dialog.getKode(),
                    dialog.getNama(), dialog.getHarga(), dialog.getExtra1(), dialog.getExtra2());
            kontrol.tambah(baru);
            modelTabel.muat(kontrol.daftar());
            perbaruiStatus();
        } catch (Exception e) {
            tampilkanGalat(e);
        }
    }

    private void aksiUbah() {
        Produk terpilih = modelTabel.barisKe(tabel.getSelectedRow());
        if (terpilih == null) {
            JOptionPane.showMessageDialog(this, "Pilih satu baris terlebih dahulu.",
                    "Belum ada pilihan", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        DialogProduk dialog = new DialogProduk(this, terpilih);
        dialog.setVisible(true);
        if (!dialog.isDisimpan()) { return; }
        try {
            Produk hasil = kontrol.buatProduk(dialog.getJenis(), dialog.getKode(),
                    dialog.getNama(), dialog.getHarga(), dialog.getExtra1(), dialog.getExtra2());
            kontrol.perbarui(hasil);
            modelTabel.muat(kontrol.daftar());
            perbaruiStatus();
        } catch (Exception e) {
            tampilkanGalat(e);
        }
    }

    private void aksiHapus() {
        Produk terpilih = modelTabel.barisKe(tabel.getSelectedRow());
        if (terpilih == null) {
            JOptionPane.showMessageDialog(this, "Pilih satu baris terlebih dahulu.",
                    "Belum ada pilihan", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this,
                "Hapus produk " + terpilih.getKode() + "?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
        if (jawab != JOptionPane.YES_OPTION) { return; }
        try {
            kontrol.hapus(terpilih);
            modelTabel.muat(kontrol.daftar());
            perbaruiStatus();
        } catch (Exception e) {
            tampilkanGalat(e);
        }
    }

    private void perbaruiStatus() {
        labelStatus.setText("Total produk: " + kontrol.jumlah()
                + "   Total nilai: Rp " + kontrol.totalNilai());
    }

    private void tampilkanGalat(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(),
                "Terjadi kesalahan", JOptionPane.ERROR_MESSAGE);
    }
}
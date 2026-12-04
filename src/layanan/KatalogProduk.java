/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package layanan;

import eksepsi.DataTidakValidException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import model.Produk;

public class KatalogProduk {
    private final List<Produk> daftar = new ArrayList<>();

    public void periksaIsi(Produk p) throws DataTidakValidException {
        if (p.getKode() == null || p.getKode().isBlank()) {
            throw new DataTidakValidException("Kode", "Kode produk tidak boleh kosong.");
        }
        if (p.getNama() == null || p.getNama().isBlank()) {
            throw new DataTidakValidException("Nama", "Nama produk tidak boleh kosong.");
        }
        if (p.getHarga() <= 0) {
            throw new DataTidakValidException("Harga", "Harga harus lebih dari nol.");
        }
    }

    public boolean adaKode(String kode) {
        for (Produk x : daftar) {
            if (x.getKode().equalsIgnoreCase(kode)) { return true; }
        }
        return false;
    }

    public void tambah(Produk p) throws DataTidakValidException {
        periksaIsi(p);
        if (adaKode(p.getKode())) {
            throw new DataTidakValidException("Kode", "Kode produk sudah ada.");
        }
        daftar.add(p);
    }

    // mengganti seluruh isi dengan data terbaru dari basis data
    public void ganti(List<Produk> baru) {
        daftar.clear();
        daftar.addAll(baru);
    }

    public List<Produk> semua() { return Collections.unmodifiableList(daftar); }

    public List<Produk> cari(String kata) {
        List<Produk> hasil = new ArrayList<>();
        for (Produk p : daftar) {
            if (p.getNama().toLowerCase().contains(kata.toLowerCase())) { hasil.add(p); }
        }
        return hasil;
    }

    public List<Produk> urutkan(Comparator<Produk> pengurut) {
        List<Produk> salinan = new ArrayList<>(daftar);
        salinan.sort(pengurut);
        return salinan;
    }

    public long totalNilai() {
        long total = 0;
        for (Produk p : daftar) { total += p.getHarga(); }
        return total;
    }
}
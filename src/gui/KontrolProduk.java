/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import basisdata.ProdukDAO;
import eksepsi.DataTidakValidException;
import eksepsi.KesalahanBasisDataException;
import eksepsi.SistemException;
import java.util.List;
import layanan.KatalogProduk;
import layanan.UrutNama;
import model.Produk;

public class KontrolProduk {
    private final ProdukDAO dao;
    private final KatalogProduk katalog = new KatalogProduk();

    public KontrolProduk(ProdukDAO dao) { this.dao = dao; }

    public void muat() throws KesalahanBasisDataException {
        katalog.ganti(dao.semua());
    }

    public List<Produk> daftar() { return katalog.urutkan(new UrutNama()); }

    public List<Produk> cari(String kata) {
        if (kata == null || kata.isBlank()) { return daftar(); }
        return katalog.cari(kata.trim());
    }

    // [Atribusi AI] Validasi dilakukan di controller, baru disimpan lewat DAO
    public void tambah(Produk p) throws SistemException {
        katalog.periksaIsi(p);
        if (katalog.adaKode(p.getKode())) {
            throw new DataTidakValidException("Kode", "Kode produk sudah ada.");
        }
        dao.simpan(p);
        muat();
    }

    public void perbarui(Produk p) throws SistemException {
        katalog.periksaIsi(p);
        dao.perbarui(p);
        muat();
    }

    public void hapus(Produk p) throws KesalahanBasisDataException {
        dao.hapus(p.getKode());
        muat();
    }

    public int jumlah() { return katalog.semua().size(); }
    public long totalNilai() { return katalog.totalNilai(); }
}
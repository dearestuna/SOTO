/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package basisdata;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import model.Produk;

public class ProdukDAOMemori implements ProdukDAO {
    private final Map<String, Produk> data = new LinkedHashMap<>();

    @Override
    public void simpan(Produk p) { data.put(p.getKode(), p); }

    @Override
    public void perbarui(Produk p) { data.put(p.getKode(), p); }

    @Override
    public void hapus(String kode) { data.remove(kode); }

    @Override
    public List<Produk> semua() { return new ArrayList<>(data.values()); }
}
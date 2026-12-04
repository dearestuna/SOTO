/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.*;

public class ModelTabelProduk extends AbstractTableModel {
    private static final String[] KOLOM = {"Kode", "Nama", "Jenis", "Harga", "Keterangan"};
    private List<Produk> data = new ArrayList<>();

    public void muat(List<Produk> baru) {
        data = new ArrayList<>(baru);
        fireTableDataChanged();
    }

    public Produk barisKe(int baris) {
        if (baris < 0 || baris >= data.size()) { return null; }
        return data.get(baris);
    }

    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return KOLOM.length; }
    @Override public String getColumnName(int c) { return KOLOM[c]; }

    @Override
    public Object getValueAt(int baris, int kolom) {
        Produk p = data.get(baris);
        switch (kolom) {
            case 0: return p.getKode();
            case 1: return p.getNama();
            case 2: return p.getJenis();
            case 3: return p.getHarga();
            default:
                if (p instanceof TopUpGame) {
                    TopUpGame t = (TopUpGame) p;
                    return t.getNamaGame() + " (" + t.getJumlahItem() + " item)";
                }
                if (p instanceof LanggananDigital) {
                    return ((LanggananDigital) p).getDurasiBulan() + " bulan";
                }
                return "";
        }
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author LENOVO
 */

public abstract class Produk {
    protected String kode;
    protected String nama;
    protected long harga;

    public Produk(String kode, String nama, long harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
    }

    public abstract String getJenis();
    public abstract String deskripsi();

    public String getKode() { return kode; }
    public String getNama() { return nama; }
    public long getHarga() { return harga; }
}
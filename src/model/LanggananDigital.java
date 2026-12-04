/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class LanggananDigital extends Produk implements Berkala {
    private int durasiBulan;

    public LanggananDigital(String kode, String nama, long harga, int durasiBulan) {
        super(kode, nama, harga);
        this.durasiBulan = durasiBulan;
    }

    @Override
    public int getDurasiBulan() { return durasiBulan; }

    @Override
    public String getJenis() { return "LANGGANAN"; }

    @Override
    public String deskripsi() {
        return nama + " | " + durasiBulan + " bulan | Rp " + harga;
    }
}

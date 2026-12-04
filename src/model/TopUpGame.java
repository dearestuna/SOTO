/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class TopUpGame extends Produk {
    private String namaGame;
    private int jumlahItem;

    public TopUpGame(String kode, String nama, long harga, String namaGame, int jumlahItem) {
        super(kode, nama, harga);
        this.namaGame = namaGame;
        this.jumlahItem = jumlahItem;
    }

    public String getNamaGame() { return namaGame; }
    public int getJumlahItem() { return jumlahItem; }

    @Override
    public String getJenis() { return "TOPUP"; }

    @Override
    public String deskripsi() {
        return nama + " | " + namaGame + " " + jumlahItem + " item | Rp " + harga;
    }
}

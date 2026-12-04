/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package uas_soto_2505181009;

import eksepsi.DataTidakValidException;
import layanan.KatalogProduk;
import layanan.UrutHarga;
import layanan.UrutNama;
import model.*;

public class UAS_SOTO_2505181009 {
    public static void main(String[] args) {
        KatalogProduk katalog = new KatalogProduk();
        try {
            katalog.tambah(new TopUpGame("TG-001", "Diamond 86", 25000, "Mobile Legends", 86));
            katalog.tambah(new TopUpGame("TG-002", "UC 60", 15000, "PUBG Mobile", 60));
            katalog.tambah(new LanggananDigital("LD-001", "Netflix Premium", 54000, 1));
            katalog.tambah(new LanggananDigital("LD-002", "Spotify Premium", 55000, 1));
            katalog.tambah(new TopUpGame("TG-001", "Duplikat", 1000, "X", 1)); // sengaja salah
        } catch (DataTidakValidException e) {
            System.out.println("Galat (" + e.getKolom() + "): " + e.getMessage());
        }

        System.out.println("--- Urut harga ---");
        for (Produk p : katalog.urutkan(new UrutHarga())) {
            System.out.println(p.deskripsi());
        }
        System.out.println("--- Urut nama ---");
        for (Produk p : katalog.urutkan(new UrutNama())) {
            System.out.println(p.deskripsi());
        }
        System.out.println("--- Cari 'premium' ---");
        for (Produk p : katalog.cari("premium")) {
            System.out.println(p.deskripsi());
        }
        System.out.println("Total nilai katalog: Rp " + katalog.totalNilai());
    }
}

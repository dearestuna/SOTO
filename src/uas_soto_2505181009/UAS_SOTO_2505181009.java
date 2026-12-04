/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package uas_soto_2505181009;

import model.*;

public class UAS_SOTO_2505181009 {
    public static void main(String[] args) {
        Produk a = new TopUpGame("TG-001", "Diamond 86", 25000, "Mobile Legends", 86);
        Produk b = new LanggananDigital("LD-001", "Netflix Premium", 54000, 1);
        System.out.println(a.deskripsi());
        System.out.println(b.deskripsi());
    }
}

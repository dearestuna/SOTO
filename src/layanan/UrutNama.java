/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package layanan;

import java.util.Comparator;
import model.Produk;

public class UrutNama implements Comparator<Produk> {
    @Override
    public int compare(Produk a, Produk b) {
        return a.getNama().compareToIgnoreCase(b.getNama());
    }
}
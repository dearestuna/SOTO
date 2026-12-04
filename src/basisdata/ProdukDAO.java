/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package basisdata;

import eksepsi.KesalahanBasisDataException;
import java.util.List;
import model.Produk;

public interface ProdukDAO {
    void simpan(Produk p) throws KesalahanBasisDataException;
    void perbarui(Produk p) throws KesalahanBasisDataException;
    void hapus(String kode) throws KesalahanBasisDataException;
    List<Produk> semua() throws KesalahanBasisDataException;
}
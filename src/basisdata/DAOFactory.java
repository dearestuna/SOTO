/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Pattern: Factory Method.
 * Pembuatan objek DAO dipusatkan di DAOFactory agar kelas lain cukup meminta
 * antarmuka ProdukDAO tanpa mengetahui implementasinya. Dengan begitu sumber
 * data dapat diganti tanpa mengubah controller maupun tampilan.
 * Dua kemungkinan : (1) memakai ProdukDAOMemori untuk pengujian tanpa
 * MySQL, (2) menambah sumber data baru, misalnya file CSV.
 */

package basisdata;

public class DAOFactory {
    public enum Sumber { MYSQL, MEMORI }

    private DAOFactory() { }
    
    // [Atribusi AI] Menyusun JavaDoc pemilihan implementasi DAO berdasarkan sumber penyimpanan
    /**
     * Membuat dan mengembalikan implementasi {@link ProdukDAO} sesuai sumber penyimpanan yang dipilih.
     * Pemusatan pembuatan objek DAO di sini memudahkan penggantian media penyimpanan tanpa mengubah kode pemanggil.
     *
     * @param sumber pilihan sumber penyimpanan ({@link Sumber#MYSQL} atau {@link Sumber#MEMORI})
     * @return instance {@link ProdukDAO} yang siap digunakan
     */
    public static ProdukDAO buatProdukDAO(Sumber sumber) {
        if (sumber == Sumber.MYSQL) {
            return new ProdukDAOMySQL();
        }
        return new ProdukDAOMemori();
    }
}
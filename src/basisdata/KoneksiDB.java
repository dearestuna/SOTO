/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package basisdata;

import eksepsi.KesalahanBasisDataException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiDB {
    private static KoneksiDB instance;
    private static final String URL = "jdbc:mysql://localhost:3306/topup_db";
    private static final String USER = "root";
    private static final String PASS = "";   

    private Connection koneksi;

    private KoneksiDB() { }

    public static synchronized KoneksiDB getInstance() {
        if (instance == null) {
            instance = new KoneksiDB();
        }
        return instance;
    }

    public Connection getKoneksi() throws KesalahanBasisDataException {
        try {
            if (koneksi == null || koneksi.isClosed()) {
                koneksi = DriverManager.getConnection(URL, USER, PASS);
            }
            return koneksi;
        } catch (SQLException e) {
            throw new KesalahanBasisDataException(
                    "Gagal terhubung ke basis data: " + e.getMessage(), e);
        }
    }
}
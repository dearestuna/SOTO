/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package basisdata;

import eksepsi.KesalahanBasisDataException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.*;

public class ProdukDAOMySQL implements ProdukDAO {

    @Override
    public void simpan(Produk p) throws KesalahanBasisDataException {
        String sql = "INSERT INTO produk (kode, nama, harga, jenis, nama_game, "
                + "jumlah_item, durasi_bulan) VALUES (?,?,?,?,?,?,?)";
        try (PreparedStatement ps = KoneksiDB.getInstance().getKoneksi().prepareStatement(sql)) {
            ps.setString(1, p.getKode());
            ps.setString(2, p.getNama());
            ps.setLong(3, p.getHarga());
            ps.setString(4, p.getJenis());
            isiKhusus(ps, 5, p);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new KesalahanBasisDataException("Gagal menyimpan produk.", e);
        }
    }

    @Override
    public void perbarui(Produk p) throws KesalahanBasisDataException {
        String sql = "UPDATE produk SET nama=?, harga=?, jenis=?, nama_game=?, "
                + "jumlah_item=?, durasi_bulan=? WHERE kode=?";
        try (PreparedStatement ps = KoneksiDB.getInstance().getKoneksi().prepareStatement(sql)) {
            ps.setString(1, p.getNama());
            ps.setLong(2, p.getHarga());
            ps.setString(3, p.getJenis());
            isiKhusus(ps, 4, p);
            ps.setString(7, p.getKode());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new KesalahanBasisDataException("Gagal memperbarui produk.", e);
        }
    }

    @Override
    public void hapus(String kode) throws KesalahanBasisDataException {
        String sql = "DELETE FROM produk WHERE kode=?";
        try (PreparedStatement ps = KoneksiDB.getInstance().getKoneksi().prepareStatement(sql)) {
            ps.setString(1, kode);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new KesalahanBasisDataException("Gagal menghapus produk.", e);
        }
    }

    @Override
    public List<Produk> semua() throws KesalahanBasisDataException {
        List<Produk> hasil = new ArrayList<>();
        String sql = "SELECT * FROM produk ORDER BY kode";
        try (PreparedStatement ps = KoneksiDB.getInstance().getKoneksi().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String kode = rs.getString("kode");
                String nama = rs.getString("nama");
                long harga = rs.getLong("harga");
                if ("TOPUP".equals(rs.getString("jenis"))) {
                    hasil.add(new TopUpGame(kode, nama, harga,
                            rs.getString("nama_game"), rs.getInt("jumlah_item")));
                } else {
                    hasil.add(new LanggananDigital(kode, nama, harga,
                            rs.getInt("durasi_bulan")));
                }
            }
        } catch (SQLException e) {
            throw new KesalahanBasisDataException("Gagal membaca data produk.", e);
        }
        return hasil;
    }

    // mengisi tiga kolom khusus: nama_game, jumlah_item, durasi_bulan
    private void isiKhusus(PreparedStatement ps, int i, Produk p) throws SQLException {
        if (p instanceof TopUpGame) {
            TopUpGame t = (TopUpGame) p;
            ps.setString(i, t.getNamaGame());
            ps.setInt(i + 1, t.getJumlahItem());
            ps.setNull(i + 2, Types.INTEGER);
        } else if (p instanceof LanggananDigital) {
            LanggananDigital l = (LanggananDigital) p;
            ps.setNull(i, Types.VARCHAR);
            ps.setNull(i + 1, Types.INTEGER);
            ps.setInt(i + 2, l.getDurasiBulan());
        } else {
            ps.setNull(i, Types.VARCHAR);
            ps.setNull(i + 1, Types.INTEGER);
            ps.setNull(i + 2, Types.INTEGER);
        }
    }
}
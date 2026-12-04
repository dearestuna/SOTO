/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package uas_soto_2505181009;

import basisdata.DAOFactory;
import basisdata.ProdukDAO;
import gui.JendelaUtama;
import gui.KontrolProduk;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class UAS_SOTO_2505181009 {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // abaikan, pakai tampilan bawaan
        }
        SwingUtilities.invokeLater(() -> {
            ProdukDAO dao = DAOFactory.buatProdukDAO(DAOFactory.Sumber.MYSQL);
            new JendelaUtama(new KontrolProduk(dao)).setVisible(true);
        });
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eksepsi;

public class DataTidakValidException extends SistemException {
    private final String kolom;

    public DataTidakValidException(String kolom, String pesan) {
        super(pesan);
        this.kolom = kolom;
    }

    public String getKolom() { return kolom; }
}
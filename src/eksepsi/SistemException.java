/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eksepsi;

public class SistemException extends Exception {
    public SistemException(String pesan) { super(pesan); }
    public SistemException(String pesan, Throwable sebab) { super(pesan, sebab); }
}
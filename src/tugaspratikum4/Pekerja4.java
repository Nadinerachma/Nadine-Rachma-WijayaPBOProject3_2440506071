/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugaspratikum4;

/**
 *
 * @author user
 */
public class Pekerja4 extends Manusia4 {
    private double gaji;
    
    public Pekerja4(String nama, int usia, String pekerjaan, double gaji) {
        super(nama, usia, pekerjaan);
        this.gaji = gaji;
    }
    
    public double getGaji() { return gaji; }
    public void setGaji(double gaji) { this.gaji = gaji; }
    
    @Override
    public String toString() {
        return "Nama: " + getNama() + ", Usia: " + usia + ", Pekerjaan: " + pekerjaan + ", Gaji: " + gaji;
        
    }
    
}

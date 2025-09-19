/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pratikum4;

/**
 *
 * @author user
 */
public class Mobil extends Kendaraan4 {
    private int jumlahPintu;
    
    public Mobil(String merek, String model, int tahun, int jumlahPintu) {
        super(merek, model, tahun);     //panggil constructor induk
        this.jumlahPintu = jumlahPintu;
        this.warna = "Hitam";           //bisa diakses karena protected
    }
    
    public void tampilkanInfo() {
        System.out.println("Merek: " + getMerek());
        System.out.println("Warna: " + warna);
        System.out.println("Jumlah pintu: " + jumlahPintu);
        
    }
    
}

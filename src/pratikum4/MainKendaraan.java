/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pratikum4;

/**
 *
 * @author user
 */
public class MainKendaraan {
    public static void main(String[] args) {
        Kendaraan4 k = new Kendaraan4("Toyota", "Avanza", 2015);
        Mobil m = new Mobil("Honda", "Jazz", 2020, 4);
        m.tampilkanInfo();
        System.out.println("Merek: " + k.getMerek());
        System.out.println("Model: " + k.getModel());
        System.out.println("Tahun: " + k.getTahun());
        
        //ubah data pakai setter
        k.setMerek("Daihatsu");
        k.setModel("Xenia");
        k.setTahun(2018);
        
        System.out.println("Setelah diubah:");
        System.out.println("Merek: " + k.getMerek());
        System.out.println("Model: " + k.getModel());
        System.out.println("Tahun: " + k.getTahun());
        
        //akses langsung karena public
        k.jenisMesin = "Besin"; 
        System.out.println("Jenis Mesin: " + k.jenisMesin);
        
        k.warna = "Hitam";
        System.out.println("Warna: " + k.warna);
        
    }
    
}

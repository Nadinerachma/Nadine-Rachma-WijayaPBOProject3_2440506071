/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugaspratikum4;

/**
 *
 * @author user
 */
public class MainManusia4 {
    public static void main(String[] args) {
        //buat objek pekerja
        Pekerja4 p = new Pekerja4("Sho", 25, "Programmer", 5000000);
        
        //tampilkan pakai toString()
        System.out.println(p.toString());
        
        //ubah nama pakai setter
        p.setNama("Seiji Amasawa");
        System.out.println("Setelah diubah: " + p.toString());
        
        //uji akses
        //System.out.println(p.nama);   //akan error
        //system.out.println(p.gaji);   //akan error
        System.out.println(p.usia);
        System.out.println("Usia: " + p.usia);
        System.out.println("Pekerjaan: " + p.pekerjaan);
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Praktikum02042026;

/**
 *
 * @author ACER
 */
import java.util.Scanner;
public class mainpersegipanjang2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         // TODO code application logic here
        //object ppl menggunakan constructor 1
         System.out.println("Object 1 menggunakan constructor");
        PersegiPanjang ppl = new PersegiPanjang();
        ppl.panjang=10;
        ppl.lebar=7;
        System.out.println("Akses method dalam main class");
        System.out.println("Luas persegi panjang ="+ppl.HitungLuas());
        System.out.println("Keliling ="+ppl.HitungKel());
        
        System.out.println();
        ppl.TampilData();
        
        //object pp2 menggunakan constructor 2
        System.out.println("Object 2 menggunakan constructor");
        PersegiPanjang pp2 = new PersegiPanjang(19,10);
        System.out.println("Akses method dalam main class");
        System.out.println("Luas persegi panjang ="+pp2.HitungLuas());
        System.out.println("Keliling ="+pp2.HitungKel());
        
        System.out.println();
        ppl.TampilData();
        
        
          //object pp3 menggunakan constructor 2
        System.out.println("\nObject 3 menggunakan constructor");
        System.out.println("Panjang dan Lebar input user");
        Scanner input =  new Scanner(System.in);
        System.out.print("Masukkan panjang = ");
        int pjg = input.nextInt();
        System.out.print("\nMasukkan lebar = ");
        int lbr = input.nextInt();
        PersegiPanjang pp3 = new PersegiPanjang(pjg,lbr);
        pp3.TampilData();
        
       
        
      
        
    
        
    }
    
}

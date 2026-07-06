/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Praktikum02042026;

/**
 *
 * @author ACER
 */
public class nilaiMahaasiswa {
    String nama,nobp;
    Double tugas, uts,uas;
    
    
    nilaiMahaasiswa(){
    
    }
    
    nilaiMahaasiswa(Double Tugas, Double Uas, Double Uts){
        tugas=Tugas;
        uas=Uas;
        uts=Uts;
        
    }
    
    double nilaiAkhir(){
        return((0.25*tugas)+(0.35*uts)+(0.4*uas));
    
    }
    
    void tampilandata(){
         System.out.println("nilai tugas      ="+tugas);
         System.out.println("nilai uas        ="+uas);
         System.out.println("nilai uts         ="+uts);
         System.out.println("rata rata nilai ="+nilaiAkhir());
         
     }
    
    
    
}

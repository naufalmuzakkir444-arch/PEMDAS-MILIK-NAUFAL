/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pemdasnaufal2;

import java.util.Scanner;

/**
 *
 * @author USER MSI
 */
public class PerhitunganTanpaParameter {

    static Scanner input = new Scanner(System.in);
    static double panjang = 0;
    static double lebar = 0;
    static double luas = 0;
    static double keliling = 0;

    public static void main(String[] args) {
        int pilihan;
        do {
            System.out.println("==== MENU PERHITUNGAN MATEMATIKA PERSEGI PANJANG (1 - 5) ====");
            System.out.println("1. Input Panjang dan Lebar");
            System.out.println("2. Hitung Luas");
            System.out.println("3. Hitung Keliling");
            System.out.println("4. Tampil Data Persegi Panjang");
            System.out.println("5. Reset Data");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            switch (pilihan) {
                case 1:
                    inputPanjangLebar();
                    break;
                case 2:
                    hitungLuas();
                    break;
                case 3:
                    hitungKeliling();
                    break;
                case 4:
                    tampilData();
                    break;
                case 5:
                    resetData();
                    break;
                case 6:
                    System.out.println("Terima kasih, program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
            System.out.println();
        } while (pilihan != 6);
    }

    public static void inputPanjangLebar() {
        System.out.println("\n--- INPUT PANJANG & LEBAR ---");
        System.out.print("Masukkan panjang: ");
        panjang = input.nextDouble();
        System.out.print("Masukkan lebar  : ");
        lebar = input.nextDouble();
        System.out.println("Data tersimpan. Panjang = " + panjang + ", Lebar = " + lebar);

    }

    public static void hitungLuas() {
        System.out.println("\n--- HITUNG LUAS PERSEGI PANJANG ---");
        if (panjang == 0 || lebar == 0) {
            System.out.println("Panjang dan lebar belum diinput! Pilih menu 1 dulu.");
        } else {
            luas = panjang * lebar;
            System.out.println("Luas = " + panjang + " x " + lebar + " = " + luas);
        }
    }
    public static void hitungKeliling() {
         System.out.println("\n--- HITUNG KELILING PERSEGI PANJANG ---");
          if (panjang == 0 || lebar == 0) {
              System.out.println("Panjang dan lebar belum diinput! Pilih menu 1 dulu.");
          } else {
              keliling = 2 * (panjang + lebar);
              System.out.println("Keliling = 2 x (" + panjang + " + " + lebar + ") = " + keliling);
          }
    }
    public static void tampilData() {
        System.out.println("\n--- DATA PERSEGI PANJANG ---");
        System.out.println("Panjang  : " + panjang);
        System.out.println("Lebar    : " + lebar);
        System.out.println("Luas     : " + luas);
        System.out.println("Keliling : " + keliling);
    }
     public static void resetData() {
        System.out.println("\n--- RESET DATA ---");
        panjang = 0;
        lebar = 0;
        luas = 0;
        keliling = 0;
        System.out.println("Semua data telah direset ke 0.");
     }
}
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
public class TugasPemdasBNaufalTentangMenuRestoran {
    static String namaMakanan;
    static int harga;
    static int total;

    static Scanner input = new Scanner(System.in);
     static void tampilkanMenu() {
        System.out.println("|=================================|");
        System.out.println("|===Menu Makanan===||===Harga=====|");
        System.out.println("|1. Ayam Goreng    ||    Rp. 10000|");
        System.out.println("|2. Nasi Goreng    ||    Rp. 12000|");
        System.out.println("|3. Mie Pangsit    ||    Rp. 10000|");
        System.out.println("|4. Pecel Ayam+Nasi||    Rp. 15000|");
        System.out.println("|5. Nasi Rames     ||     Rp. 8000|");
        System.out.println("|6. Jus Jeruk      ||     Rp. 5000|");
        System.out.println("|7. Teh Manis      ||     Rp. 2000|");
        System.out.println("|==================||=============|");
     }
     static void pilihMenu() {
          System.out.print("Masukan Pilihan Anda : ");
          int pilih = input.nextInt();
          switch (pilih) {
               case 1:
                namaMakanan = "Ayam Goreng";
                harga = 10000;
                break;
            case 2:
                namaMakanan = "Nasi Goreng";
                harga = 12000;
                break;
            case 3:
                namaMakanan = "Mie Pangsit";
                harga = 10000;
                break;
            case 4:
                namaMakanan = "Pecel Ayam+Nasi";
                harga = 15000;
                break;
            case 5:
                namaMakanan = "Nasi Rames";
                harga = 8000;
                break;
            case 6:
                namaMakanan = "Jus Jeruk";
                harga = 5000;
                break;
            case 7:
                namaMakanan = "Teh Manis";
                harga = 2000;
                break;
            default:
                namaMakanan = "Tidak Ada";
                harga = 0;
          }
          System.out.println("\n" + namaMakanan);
     }
      static void hitungTotal() {
        System.out.print("Masukan Jumlah Porsi : ");
        int porsi = input.nextInt();
        total = harga * porsi;

        System.out.println("Total Harganya        : Rp. " + total);
      }
      static void pembayaran() {
          System.out.print("Dibayar               : Rp. ");
        int bayar = input.nextInt();

        int kembali = bayar - total;

        System.out.println("Kembali               : Rp. " + kembali);
      }
       public static void main(String[] args) {
           String ulang = "Y";

        while (ulang.equalsIgnoreCase("Y")) {
            tampilkanMenu();
            pilihMenu();
            hitungTotal();
            pembayaran();

            System.out.print("\nMasih Ada Yang Lain Y/T : ");
            ulang = input.next();
        }
          System.out.println("Terima kasih sudah memesan!");
       }
}

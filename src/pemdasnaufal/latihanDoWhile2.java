package pemdasnaufal;

import java.util.Scanner;

public class latihanDoWhile2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int angka;
        System.out.print("Jumlah Anak Ayam : ");
        angka = input.nextInt();
        System.out.println("Tek Kotek Kotek Kotek Anak Ayam Turun Berkotek");
        int i = angka;
        while (i > 1) {
            angka--;
            System.out.println("Anak Ayam Turunlah " + 1 + " Mati satu tinggallah " + angka);
            if (angka == 1) {
                System.out.println("Anak Ayam Turunlah " + angka + " Mati satu tinggal induknya");
            }
            i--;
        }
    }
}

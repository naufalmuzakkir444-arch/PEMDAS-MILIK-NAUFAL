/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pemdasnaufal;

import java.util.Scanner;

/**
 *
 * @author USER MSI
 */
public class latihanWhile2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int angka;

        System.out.print("Jumlah Anak Ayam :");
        angka = input.nextInt();

        System.out.println("Tek Kotek Kotek Kotek Anak Ayam Turun Berkotek");
        int i = angka;
        while (i > 1) {
            angka--;

            System.out.println("Anak Ayam Turunlah " + i + " Mati satu tinggallah " + angka);
            if (angka == 1) {

                System.out.println("Anak Ayam Turunlah " + angka + " Mati satu tinggal induknya");

            }
            i--;
        }
    }
}

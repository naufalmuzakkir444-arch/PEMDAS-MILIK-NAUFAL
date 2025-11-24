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
public class dowhileIOModulo {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int angka, mod, hasilBagi;
        int i = 1;
        System.out.print("Masukkan Angka : ");
        angka = input.nextInt();
        do {
            hasilBagi = angka / 1;
            mod = angka % i;
            System.out.println(angka + " : " + i + " = " + hasilBagi + " sisa " + mod);
            i++;
        } while (i <= 10);
    }
}

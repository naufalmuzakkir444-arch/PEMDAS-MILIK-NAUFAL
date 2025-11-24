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
public class BelajarFungsi2 {

    static int sisi = 0;

    static int luasPersegi() {
        int hasil = sisi * sisi;
        return hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan Sisi Persegi: ");
        sisi = input.nextInt();
        int luas = luasPersegi();
        System.out.println("Sisi Persegi: " + sisi);
        System.out.println("Luas Persegi: " + luas);
    }
}

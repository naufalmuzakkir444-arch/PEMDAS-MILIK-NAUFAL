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
public class MembalikStringDoWhile {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan kata: ");
        String kata = in.nextLine();
        String hasil = "";
        int i = kata.length() - 1;

        if (kata.length() > 0) {
            do {
                hasil += kata.charAt(i);
                i--;
            } while (i >= 0);
        }

        System.out.println("Kata terbalik: " + hasil);
    }
}

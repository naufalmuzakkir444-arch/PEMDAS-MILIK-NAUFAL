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
public class GantiKarakterWhile {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan kata atau kalimat: ");
        String teks = in.nextLine();
        String hasil = "";
        int i = 0;

        while (i < teks.length()) {
            char c = teks.charAt(i);
            if (c == 'a' || c == 'A') {
                hasil += '@';
            } else {
                hasil += c;
            }
            i++;
        }

        System.out.println("Hasil: " + hasil);
    }
}

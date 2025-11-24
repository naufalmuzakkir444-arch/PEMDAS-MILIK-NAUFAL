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
public class HitungKataDoWhile {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan kalimat: ");
        String kalimat = in.nextLine();
        int i = 0;
        int jumlah = 1;

        if (kalimat.length() > 0) {
            do {
                if (kalimat.charAt(i) == ' ') {
                    jumlah++;
                }
                i++;
            } while (i < kalimat.length());
        }

        System.out.println("Jumlah kata: " + jumlah);

    }
}

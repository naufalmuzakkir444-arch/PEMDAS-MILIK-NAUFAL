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
public class HitungVokalDoWhile {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan kalimat: ");
        String kalimat = in.nextLine().toUpperCase();
        int i = 0;
        int jumlah = 0;

        if (kalimat.length() > 0) {
            do {
                char c = kalimat.charAt(i);
                if (c == 'A' || c == 'I' || c == 'U' || c == 'E' || c == 'O') {
                    jumlah++;
                }
                i++;
            } while (i < kalimat.length());
        }

        System.out.println("Jumlah huruf vokal: " + jumlah);

    }
}

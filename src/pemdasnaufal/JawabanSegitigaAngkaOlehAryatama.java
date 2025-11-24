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
public class JawabanSegitigaAngkaOlehAryatama {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int ukuran = 5;

        System.out.print("input number: ");
        ukuran = input.nextInt();

        for (int y = 1; y < ukuran; y++) {
            for (int x = ukuran - y + 1; x <= ukuran; x++) {
                System.out.print(x + " ");
            }
            System.out.println();
        }
    }
}

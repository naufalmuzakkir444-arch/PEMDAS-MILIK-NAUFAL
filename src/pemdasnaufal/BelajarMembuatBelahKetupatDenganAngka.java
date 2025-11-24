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
public class BelajarMembuatBelahKetupatDenganAngka {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan tinggi belah ketupat (ganjil): ");
        int n = input.nextInt();

        if (n % 2 == 0) {
            System.out.println("Harus angka ganjil!");
            return;
        }

        int mid = n / 2;

        for (int i = 0; i <= mid; i++) {
            for (int j = 0; j < mid - i; j++) {
                System.out.print("  ");
            }
            for (int k = 1; k <= 2 * i + 1; k++) {
                System.out.print(k + " ");
            }
            System.out.println();
        }
        for (int i = mid - 1; i >= 0; i--) {
            for (int j = 0; j < mid - i; j++) {
                System.out.print("  ");
            }
            for (int k = 1; k <= 2 * i + 1; k++) {
                System.out.print(k + " ");
            }
            System.out.println();
        }
    }
}

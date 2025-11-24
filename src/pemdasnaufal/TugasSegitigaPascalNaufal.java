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
public class TugasSegitigaPascalNaufal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Pascal's Triangle Pattern");
        System.out.print("Enter the number of rows: ");
        int rows = scanner.nextInt();
        printPascalsTriangle(rows);
        scanner.close();
    }

    public static void printPascalsTriangle(int rows) {
        for (int i = 0; i < rows; i++) {
            int number = 1;
            for (int j = 0; j < rows - i - 1; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j <= i; j++) {
                System.out.print(number + " ");
                number = number * (i - j) / (j + 1);
            }
            System.out.println();
        }
    }
}

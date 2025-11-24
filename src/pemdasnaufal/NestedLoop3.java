package pemdasnaufal;

import java.util.Scanner;

public class NestedLoop3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int rows, columns, angka = 1;

        System.out.print("Enter the number of rows: ");
        rows = scanner.nextInt();
        System.out.print("Enter the number of columns: ");
        columns = scanner.nextInt();
        for (int i = 1; i <= rows; i++) {
            System.out.println(" ");
            for (int j = 1; j <= columns; j++) {
                System.out.print(angka + " ");
                angka++;
            }
        }
        System.out.println("");

    }
}

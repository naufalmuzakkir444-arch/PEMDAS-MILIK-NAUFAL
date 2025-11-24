package pemdasnaufal;

import java.util.Scanner;

public class SegitigaBintang {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input your number: ");
        int n = input.nextInt();

        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                if (i == n || j == 1 || j == i) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println(" ");
        }
    }
}

package pemdasnaufal;

import java.util.Scanner;

public class ContohTugasSegitigaPascal {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jumlah baris segitiga pascal: ");
        int n = input.nextInt();
        input.close();

        for (int i = 0; i < n; i++) {

            for (int s = 0; s < n - i; s++) {
                System.out.print(" ");
            }

            int angka = 1;
            for (int j = 0; j <= i; j++) {
                System.out.print(angka + " ");
                angka = angka * (i - j) / (j + 1);
            }
            System.out.println();
        }
    }
}

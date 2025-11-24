/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pemdasnaufal2;

/**
 *
 * @author USER MSI
 */
public class BelajarParametergetSquare {

    private static int getSquare(int x) {
    return x * x;
    }
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++ ) {
            int result = getSquare(i);
            System.out.println("Square of " + i + " is: " + result);
        }
    }
}

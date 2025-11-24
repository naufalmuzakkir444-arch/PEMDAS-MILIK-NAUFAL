/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pemdasnaufal2;

/**
 *
 * @author USER MSI
 */
public class BelajarParameterswapFunction {
    public static void main(String[] args) {
        int a = 30;
        int b = 45;
        System.out.println("Sebelum swapping, a = " + a + " and b = " + b);
        swapFunction(a, b);
        System.out.println("Setelah swapping, a = " + a + " and b is " + b);
    }
    public static void swapFunction(int a, int b) {
        System.out.println("Sebelum swapping, a = " + a + " b = " + b);
        int c = a;
        a = b;
        b = c;
        System.out.println("Setelah swapping, a = " + a + " b = " + b);
    }
}

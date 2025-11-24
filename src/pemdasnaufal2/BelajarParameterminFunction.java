/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pemdasnaufal2;

/**
 *
 * @author USER MSI
 */
public class BelajarParameterminFunction {
   public static void main(String[] args) {
       int a = 11;
       int b = 6;
       int c = minFunction(a, b);
       System.out.println("Minimum Value = " + c);
   } 
   public static int minFunction(int n1, int n2) {
       int min;
       if (n1 > n2) 
           min = n2;
       else
           min = n1;
       return min;
   }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pemdasnaufal2;

/**
 *
 * @author USER MSI
 */
public class ParameterFactorial {
   static int factorial(int n){ 
       if (n == 0)
           return 1;
       else
           return(n * factorial(n-1));
}
   public static void main(String[] args) {
       int i,fact = 1;
       int number = 4; 
       fact = factorial(number); 
       System.out.println("Factorial of " + number + " is: " + fact);
   }
   }

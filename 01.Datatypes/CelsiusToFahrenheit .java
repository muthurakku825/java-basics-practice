/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package celsiustofahrenheit;

/**
 *
 * @author muthu
 */
import java.util.Scanner;
public class CelsiusToFahrenheit {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Celsius Value: ");
        double cel = sc.nextDouble();
        System.out.println();
        double fer = (cel * 9/5)+32;
        double fercel = (fer - 32)*5/9;
        System.out.println("Celsius To Fahrenheit ");
        System.out.printf("Celsius: %.2f%n", cel);
        System.out.printf("Fahrenheit: %.2f%n", fer);
        System.out.println();
        System.out.println("Fahrenheit To Celsius ");
        System.out.printf("Celsius: %.2f%n",fercel);
        
        sc.close();
        
    }
    
}

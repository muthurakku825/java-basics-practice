/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package simpleinterest;

/**
 *
 * @author muthu
 */
import java.util.Scanner;
public class Simpleinterest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Original Amount: ");
        double amount = sc.nextDouble();
        System.out.print("Enter Rate of Interest: ");
        double interest = sc.nextDouble();
        System.out.print("Enter Time(Years): ");
        int year = sc.nextInt();
        
        System.out.println();
        double si = (amount * interest * year)/100;
        double total = si+amount;
        System.out.println("------------Simple Interest-------------");
        System.out.println("Original Amount:" +amount);
        System.out.println("Rate of interest:" +interest);
        System.out.println("Time:" +year );
        System.out.println("Simple Interest: " +si);
        System.out.println("Total Amount: " +total);
        
        sc.close();
    }
    
}

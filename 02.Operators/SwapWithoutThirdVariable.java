/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package swapvariable;

/**
 *
 * @author muthu
 */

import java.util.Scanner;

public class Swapvariable {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter First Number: ");
        int a = sc.nextInt();
        System.out.print("Enter Second Number: ");
        int b = sc.nextInt();

        System.out.println("Before Swapping: ");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        
        a = a+b;
        b = a-b;
        a = a -b;
        
        
        System.out.println("After Swapping: ");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        
        sc.close();
    }

    
}

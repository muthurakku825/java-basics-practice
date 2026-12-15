/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package areaofcircle;

/**
 *
 * @author muthu
 */
import java.util.Scanner;

public class Areaofcircle {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Radius: ");
        double radius = sc.nextDouble();
        
        double area = Math.PI * radius * radius;
        System.out.printf("Radius: %.2f%n", radius);
        System.out.printf("Area of Circle: %.2f%n", area);
    }
    
}

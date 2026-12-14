/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package student.details;

/**
 *
 * @author muthu
 */
import java.util.Scanner;
public class StudentDetails {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
     
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student name: ");
        String name = sc.nextLine();
        System.out.print("Enter Register Number: ");
        long reg = sc.nextLong();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        System.out.print("Enter Percentage: ");
        double per = sc.nextDouble();
        System.out.print("Enter Grade: ");
        char grade = sc.next().charAt(0);
        System.out.println();

        System.out.println("--------------Student Details----------- ");
        System.out.println("Name: " +name);
        System.out.println("Register Number: " +reg);
        System.out.println("Age: " +age);
        System.out.println("Percentage: " +per);
        System.out.println("Grade: " +grade);
        System.out.println("----------------------------------------");
        sc.close();
    }
    
}
    

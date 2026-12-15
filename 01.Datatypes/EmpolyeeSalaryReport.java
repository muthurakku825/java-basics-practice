/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package empolyeesalaryreport;

/**
 *
 * @author muthu
 */
import java.util.Scanner;
public class Empolyeesalaryreport {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        
        System.out.print("Enter Basic Salary: ");
        double salary = sc.nextDouble();
        System.out.print("Enter Bouns: ");
        double bouns = sc.nextDouble();
        System.out.print("Enter Dedction: ");
        double ded = sc.nextDouble();
        
        double net = (salary + bouns)-ded;
        System.out.println();
        
        //output formatting -20s 
        // - is left alignment
        // 20 width of string
        // 05d is a 5 digits
        
        System.out.println("================EMPOLYEE SALARY REPORT================");
        System.out.printf("%-20s : %05d%n","Empolyee ID",id);
        System.out.printf("%-20s : %s%n","Empolyee Name",name);
        System.out.printf("%-20s : %.2f%n","Basic Salary",salary);
        System.out.printf("%-20s : %.2f%n","Bouns",bouns);
        System.out.printf("%-20s : %.2f%n","Deduction",ded);
        System.out.println("------------------------------------------------------");
        System.out.printf("%-20s : %.2f%n","Net Salary",net);
        System.out.println("======================================================");
        
        sc.close();
        
    }
    
}

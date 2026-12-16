/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package student.scholarship.calculator;

/**
 *
 * @author muthu
 */
import java.util.Scanner;
import java.math.BigInteger;
public class StudentScholarshipCalculator {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Register Number: ");
        BigInteger reg = sc.nextBigInteger();
        int total=0;
        System.out.println("Enter your 5 Subject Marks: ");
        int mark;
        for(int i = 1; i<=5; i++){
            mark= sc.nextInt();
            total+=mark;
            
        }
       
        
        System.out.print("Enter Attendance Percentage: ");
        int att = sc.nextInt();
        
        // -------ARITHMETIC OPERATOR----------
        double average = (double) total/5;
        double per = (double) total/500 *100;
        
        System.out.println();
        System.out.println("----------------STUDENT REPORT-------------");
        System.out.printf("%-20s  : %s%n", "Student Name",name);
        System.out.printf("%-20s  : %d%n", "Register Number",reg);
        System.out.printf("%-20s  : %d%n", "Total",total);
        System.out.printf("%-20s  : %.2f%n", "Average",average);
        System.out.printf("%-20s  : %.2f%%%n", "Percentage",per);
        
        System.out.println("--------------------------------------------");
        
        //--------RELATIONAL OPERATOR & LOGICAL OPERATOR-----------
        if(average >= 85 && att>=90){
                if(average >=50 && att >=75){
                System.out.printf("%-20s : %s%n","Scholarship Eligible", "Eligible");
                System.out.printf("%-20s : %s%n","Exam Eligible"," Eligible");
                }
        }else{
                    System.out.printf("%-20s : %s%n","Scholarship Eligible", "Not Eligible");
                    System.out.printf("%-20s : %s%n","Exam Eligible"," Not Eligible");
                
                }
        System.out.print("Result: " + ((average>=50) ? "Pass" : "Fail"));
        
        sc.close();
        
   }
    
}

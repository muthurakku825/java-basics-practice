/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package marksheetgenerator;

/**
 *
 * @author muthu
 */
import java.util.Scanner;
public class Marksheetgenerator {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Register No: ");
        int reg = sc.nextInt();
        System.out.print("Enter Tamil Mark: ");
        int tamil = sc.nextInt();
        System.out.print("Enter English Mark: ");
        int eng = sc.nextInt();
        System.out.print("Enter Maths Mark: ");
        int mat = sc.nextInt();
        System.out.print("Enter Science Mark: ");
        int sci = sc.nextInt();
        System.out.print("Enter Computer Sience Mark: ");
        int soc = sc.nextInt();
        System.out.println();
        
        int total = tamil+eng+mat+sci+soc;
        double average = (double)total/500*100;
        double per = (double)total/500*100;
        System.out.println("===============STUDENT MARKSHEET===================");
        System.out.printf("%-25s : %s%n","Student Name",name);
        System.out.printf("%-25s : %05d%n","Register Number",reg);
        System.out.println("----------------------------------------------");
        System.out.printf("%-20s : %d%n","Tamil",tamil);
        System.out.printf("%-20s : %d%n","English",eng);
        System.out.printf("%-20s : %d%n","Maths",mat);
        System.out.printf("%-20s : %d%n","Science",sci);
        System.out.printf("%-20s : %d%n","Computer Sience",soc);
        System.out.println("----------------------------------------------");
        System.out.printf("%-20s : %d%n","Total",total);
        System.out.printf("%-20s : %.2f%n","Average",average);
        System.out.printf("%-20s : %.2f%%%n","Percentage",per);
        System.out.println("===================================================");
        sc.close();
    }
    
}

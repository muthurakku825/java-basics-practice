/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bitwiseoperator;

/**
 *
 * @author muthu
 */
import java.util.Scanner;
public class Bitwiseoperator {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();
        
        if((a & 1)==0){
            System.out.println(a+ "is a Even");
        }else{
            System.out.println(a+ "is Odd");
        
    }
    
}
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package findlargestnumber;

/**
 *
 * @author muthu
 */
import java.util.Scanner;
public class Findlargestnumber {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter a First Number: ");
        int a = sc.nextInt();
        System.out.print("Enter a Second Number: ");
        int b = sc.nextInt();
        System.out.print("Enter a Third Number: ");
        int c = sc.nextInt();
        System.out.println();
        
        if(a>=b && a>=c){
            System.out.println(a + "is Largest Number.");
            
        }else if(b>=a && b>=c){
            System.out.println(b + "is Largest Number.");
            
        }else{
            System.out.println(c +  "is Largest Number");
        }
        
        sc.close();
        
    }
    
}

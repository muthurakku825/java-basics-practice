/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package check.vowels;

/**
 *
 * @author muthu
 */
import java.util.Scanner;
public class CheckVowels {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Character: ");
        char ch = sc.next().charAt(0);
        ch = Character.toLowerCase(ch);
        if(Character.isLetter(ch)){
            switch(ch){
            case 'a':
                System.out.println(ch + " is a vowel");
                break;  
            case 'e':
                System.out.println(ch + " is a vowel");
                break;  
            case 'i':
                System.out.println(ch + " is a vowel");
                break;  
            case 'o':
                System.out.println(ch + " is a vowel");
                break;   
            case 'u':
                System.out.println(ch + " is a vowel");
                break; 
            default:
                System.out.println(ch + " is a consonant");
                break;   
        }
        }else{
            System.out.println("Invalid Character");
        }
        sc.close();
    }
    
}

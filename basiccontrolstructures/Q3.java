/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package basiccontrolstructures;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class Q3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Input the 1st number: ");
        int num1 = scanner.nextInt();
        
        System.out.println("Input 2nd number: ");
        int num2 = scanner.nextInt();
        
        System.out.println("Input 3rd number: ");
        int num3 = scanner.nextInt();
        
        int greatest = num2;
        
        if (num1 > greatest) {
               greatest = num1;
               
        }
        if (num3 > greatest){
            greatest = num3;
        }
        
        System.out.println("The greatest: " + greatest);
        scanner.close();
    }            
   
}
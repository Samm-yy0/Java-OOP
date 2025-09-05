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
public class Q9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Input number of rows: ");
        int rows = scanner.nextInt();
     
   
        if (rows <= 0) {
            System.out.println("Please enter a positive integer.");
            return;
        }

        // Outer loop for each row
        for (int i = 1; i <= rows; i++) {
            // Inner loop to print numbers in each row
            for (int j = 1; j <= i; j++) {
                System.out.print(j); // Print numbers in the same row
            }
            System.out.println(); // Move to the next line after each row
        }

}
        
        
    }
    


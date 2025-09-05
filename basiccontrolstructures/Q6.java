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
public class Q6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter range: ");
        int range = 0;
        
        while (true) {
            if (scanner.hasNextInt()) {
                range = scanner.nextInt();
                if (range > 0) {
                    break;
                } else {
                    System.out.print("Please enter a positive integer: ");
                }
            } else {
                System.out.print("Invalid input. Please enter a positive integer: ");
                scanner.next();
        }

        System.out.println("Multiplication Table:");
        for (int i = 1; i <= range; i++) {
            for (int j = 1; j <= range; j++) {
                System.out.print(i * j + "\t"); 
            }
            System.out.println(); 
        }

        scanner.close();
    }
}
        
    }


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package basicdatatype;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class Q4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Input weight in pounds ");
        double weight = input.nextDouble();
        
        System.out.print("Input height in inches ");
        double inches = input.nextDouble();
        
        double BMI = weight * 0.45359237 /(inches * 0.0254 * inches * 0.0254 );
        System.out.print("Body Mass Index is " + BMI + "\n");
        
       
    }
}


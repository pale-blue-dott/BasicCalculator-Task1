package com.app;

import java.util.InputMismatchException;
import java.util.Scanner;


public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean calculateOnceMore =true;
        while(calculateOnceMore) {
        	System.out.println("Simple Calculator");
        	System.out.println("1. Add");
        	System.out.println("2. Subtract");
        	System.out.println("3. Multiply");
        	System.out.println("4. Divide");
        	System.out.print("Enter your choice (1-4): ");
        	int choice = scanner.nextInt();
        	System.out.print("Enter first number: ");
        	double num1 = scanner.nextDouble();
        	System.out.print("Enter second number: ");
        	double num2 = scanner.nextDouble();
        	switch (choice) {
            	case 1:
            		System.out.println("Result: " + add(num1, num2));
            		break;
            	case 2:
            		System.out.println("Result: " + subtract(num1, num2));
            		break;
            	case 3:
            		System.out.println("Result: " + multiply(num1, num2));
            		break;
            	case 4:
            		if (num2 != 0) {
            			System.out.println("Result: " + divide(num1, num2));
            		} else {
            			System.out.println("Error: Cannot divide by zero");
            		}
            		break;
            	default:
            		System.out.println("Invalid choice");
            }
        	System.out.print("Do you want to calculate one more time?: Enter true/false: ");
    		calculateOnceMore=scanner.nextBoolean();
    		System.out.println("                            .                           ");
    		
     
        	
       	
    	}
        	scanner.close();
        	System.out.println("<-------thankyou for using our calculator application-------->");
        	
        }
    public static double add(double num1, double num2) {
    	return num1 + num2;
		
    }
    public static double subtract(double num1, double num2 ) {
        return num1 - num2;
    }
    public static double multiply(double num1, double num2) {
        return num1 * num2;
    }
    public static double divide(double num1, double num2) {
    		 return  num1 / num2;
	}
}

package com.ncu;

import java.util.Scanner;

//DOD 1: Create a user-defined exception
class CheckArgumentException extends Exception {
 public CheckArgumentException(String message) {
     super(message);
 }
}

public class Exp8Q1 {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     try {
         // DOD 2: Ask the user to enter the number of arguments
         System.out.print("Enter number of arguments: ");
         int n = sc.nextInt();

         // Check if arguments are less than 5
         if (n < 5) {
             throw new CheckArgumentException("Error: At least 5 arguments are required!");
         }

         int[] numbers = new int[n]; 

         // DOD 3: Use for loop to enter the arguments
         System.out.println("Enter " + n + " integer values:");
         for (int i = 0; i < n; i++) {
             numbers[i] = sc.nextInt();
         }

         // DOD 4: Calculate sum of first 5 values
         int sum = 0;
         for (int i = 0; i < 5; i++) {
             sum += numbers[i];
         }

         System.out.println("Sum of first five arguments is: " + sum);

     } catch (CheckArgumentException e) {
         System.out.println(e.getMessage());
     }
 }
}

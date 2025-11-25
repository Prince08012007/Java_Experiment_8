package com.ncu;
//Custom exception class
class MyException extends Exception {

 // String reference to store the argument
 private String message;

 // DOD 1: Accept a string argument and store it
 public MyException(String message) {
     this.message = message;
 }

 // DOD 2: Separate function to print the stored string
 public void printMessage() {
     System.out.println("Stored Message: " + message);
 }
}

public class Exp8Q5 {

 public static void main(String[] args) {

     try {
         // Throwing the custom exception
         throw new MyException("This is my custom exception message!");
     }
     catch (MyException e) {
         // Calling the separate function to print the stored message
         e.printMessage();
     }

     System.out.println("Program ended normally.");
 }
}

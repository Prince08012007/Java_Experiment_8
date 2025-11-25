package com.ncu;
public class Exp8Q2 {
    public static void main(String[] args) {
        try {
            // Throwing an Exception with a String message
            throw new Exception("This is the exception message!");
        }
        catch (Exception e) {
            // Catching and printing the message
            System.out.println("Caught Exception: " + e.getMessage());
        }
        finally {
            // Final block message
            System.out.println("Finally block executed.");
        }

    }
}

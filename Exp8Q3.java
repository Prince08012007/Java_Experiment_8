package com.ncu;

public class Exp8Q3 {

//public class ThreeLevelHierarchyDemo {

 // Level 1 (base) exception
 static class BaseException extends Exception {
     public BaseException(String msg) {
         super(msg);
     }
 }

 // Level 2: subclass of BaseException
 static class MidException extends BaseException {
     public MidException(String msg) {
         super(msg);
     }
 }

 // Level 3: subclass of MidException (most specific)
 static class TopException extends MidException {
     public TopException(String msg) {
         super(msg);
     }
 }

 static class A {
    
     void riskyAction() throws BaseException {
         throw new BaseException("Exception thrown by A (BaseException).");
     }
 }

 static class B extends A {
     @Override
     void riskyAction() throws MidException {
         throw new MidException("Exception thrown by B (MidException).");
     }
 }

 static class C extends B {
     @Override
     void riskyAction() throws TopException {
         throw new TopException("Exception thrown by C (TopException).");
     }
 }
 public static void main(String[] args) {
     A a = new C();

     try {
         a.riskyAction();
     }
     catch (TopException te) {
         System.out.println("Caught TopException: " + te.getMessage());
     }
     catch (MidException me) {
         System.out.println("Caught MidException: " + me.getMessage());
     }
     catch (BaseException be) {
         System.out.println("Caught BaseException: " + be.getMessage());
     }

     System.out.println("Program continues after exception handling.");
 }
}

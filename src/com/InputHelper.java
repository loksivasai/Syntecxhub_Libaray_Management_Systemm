package com;


import java.util.Scanner;

public class InputHelper {

 public static String readNonEmptyString(Scanner sc, String msg) throws InvalidInputException 
 {
     System.out.print(msg);
     String input = sc.nextLine().trim();
     if (input.isEmpty()) {
         throw new InvalidInputException("Input cannot be empty!");
     }
     return input;
 }

 public static double readPositiveDouble(Scanner sc, String msg) throws InvalidInputException 
 {
     System.out.print(msg);
     try {
         double val = Double.parseDouble(sc.nextLine());
         if (val < 0) throw new InvalidInputException("Price must be positive!");
         return val;
     } 
     catch (NumberFormatException e) 
     {
         throw new InvalidInputException("Please enter a valid number!");
     }
 }

 public static int readInt(Scanner sc, String msg) throws InvalidInputException 
 {
     System.out.print(msg);
     try {
         return Integer.parseInt(sc.nextLine());
     }
     catch (NumberFormatException e)
     {
         throw new InvalidInputException("Please enter a valid integer!");
     }
 }
}

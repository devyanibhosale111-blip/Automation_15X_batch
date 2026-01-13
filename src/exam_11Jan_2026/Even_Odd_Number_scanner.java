package exam_11Jan_2026;

import java.util.Scanner;

public class Even_Odd_Number_scanner {
   public static void main(String[] args) {
       // Write a Java program to check whether a given number is even or odd using arithmetic operators

       Scanner Sc=new Scanner(System.in);
       System.out.println("Enter 1st No");
       int number= Sc.nextInt();

       if (number%2==0){
           System.out.println("Even number is" + number);
       }
else {
           System.out.println("odd number is" + number);
       }
Sc.close();
    }
}

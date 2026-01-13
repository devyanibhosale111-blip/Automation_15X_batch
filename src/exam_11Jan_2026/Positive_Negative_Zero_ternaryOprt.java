package exam_11Jan_2026;

import java.util.Scanner;

public class Positive_Negative_Zero_ternaryOprt {
    public static void main(String[] args) {


        //Write a Java program to check whether a given number is positive, negative, or zero using the ternary operator.

        //int num = 0;
        Scanner Sc=new Scanner(System.in);
        System.out.println("Enter 1st No");
        int num= Sc.nextInt();
//// Nested ternary operator
                String result = (num > 0) ? "Positive"
                : (num < 0) ? "Negative"
                : "zero";
        System.out.println("Given number is "+ result);
    }
}
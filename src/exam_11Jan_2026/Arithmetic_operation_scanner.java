package exam_11Jan_2026;

import java.util.Scanner;

public class Arithmetic_operation_scanner {
    public static void main(String[] args) {
        //Description:
        //Write a Java program that takes two integer numbers and prints their sum, difference, multiplication,
        // division, and remainder.

    Scanner Sc=new Scanner(System.in);
        System.out.println("Enter integer No ="  );
        int no1=Sc.nextInt();

        System.out.println("Enter 2nd integer No =  "  );
         int no2=Sc.nextInt();

        int sum=no1 + no2;
        System.out.println("Sum= "+ sum );

        int multiplication=no1 * no2;
        System.out.println("multi = "+ multiplication );

        int division=no1 / no2;
        System.out.println("div= "+ division);

        int difference=no1 - no2;
        System.out.println("diff= "+ difference );

        int remainder=no1 % no2;
        System.out.println("Remander= "+ remainder );

    }
}

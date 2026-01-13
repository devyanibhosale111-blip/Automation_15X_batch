package exam_11Jan_2026;

import java.util.Scanner;

public class Months_Finder_Scanner_SwitchCond {
    public static void main(String[] args) {
        //Write a Java program to print the month name based on the month number (1–12) using a switch statement.
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter month name");
        int months= sc.nextInt();

        switch(months) {
            case 1:
                System.out.println("january");
                break;
            case 2:
                System.out.println("feb");
                break;
            case 3:
                System.out.println("March");
                break;
            case 4:
                System.out.println("April");
                break;
            case 5:
                System.out.println("May");
                break;
            case 6:
                System.out.println("june");
                break;
            case 7:
                System.out.println("jully");
                break;
            case 8:
                System.out.println("August");
                break;
            case 9:
                System.out.println("September");
                break;
            case 10:
                System.out.println("Octomber");
                break;
            case 11:
                System.out.println("November");
                break;
            case 12:
                System.out.println("December");
                break;
            default:
                System.out.println("Invalid no");
                break;

        }//switch
    }//main M
}//class

 /*package exam_11Jan_2026;

import java.util.Scanner;

public class Months_Finder_Scanner_SwitchCond {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Ask user to enter month name
        System.out.println("Enter month name:");
        String month = sc.nextLine().toLowerCase(); // convert to lowercase

        switch (month) {

            case "january":
                System.out.println("Month number: 1");
                break;

            case "february":
                System.out.println("Month number: 2");
                break;

            case "march":
                System.out.println("Month number: 3");
                break;

            case "april":
                System.out.println("Month number: 4");
                break;

            case "may":
                System.out.println("Month number: 5");
                break;

            case "june":
                System.out.println("Month number: 6");
                break;

            case "july":
                System.out.println("Month number: 7");
                break;

            case "august":
                System.out.println("Month number: 8");
                break;

            case "september":
                System.out.println("Month number: 9");
                break;

            case "october":
                System.out.println("Month number: 10");
                break;

            case "november":
                System.out.println("Month number: 11");
                break;

            case "december":
                System.out.println("Month number: 12");
                break;

            default:
                System.out.println("Invalid month name");
        }

        sc.close();
    }
}

*/




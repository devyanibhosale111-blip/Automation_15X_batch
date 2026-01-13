package exam_11Jan_2026;

public class Break_statement_Dowhile {
    public static void main(String[] args) {
        //Write a Java program to print numbers from 1 to 10, but stop the loop when the number becomes 5 using the break statement.

        int i=1;
        do {
            System.out.println(i);
             i++;//increment

            if (i==5){   //condition check

            break;  // stops the loop when i becomes 5
            }
        }while (i<=10);//








    }
}

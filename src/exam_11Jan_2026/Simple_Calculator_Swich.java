package exam_11Jan_2026;

public class Simple_Calculator_Swich {
    public static void main(String[] args) {
        //Write a Java program to perform addition, subtraction, multiplication, or division based on user choice using a switch statement.
        int num1=10;
        int nub2=20;
        int choice=4;//1-Add, 2-Sub, 3-Mul, 4-Div
         switch (choice) {
             case 1:
                 System.out.println(num1+nub2);
                 break;
             case 2:
                 System.out.println(num1-nub2);
                 break;
             case 3:
                 System.out.println(num1*nub2);//200
                 break;
             case 4:
                 System.out.println(num1/nub2);//0
                 break;












         }

    }
}

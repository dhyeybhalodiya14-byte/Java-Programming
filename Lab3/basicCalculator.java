package Lab3;

import java.util.Scanner;

public class basicCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter first num = ");
        float a= sc.nextFloat();
        System.out.print("enter second num = ");
        float b = sc.nextFloat();
        System.out.print("Select between 1-4 :- ");
        int n = sc.nextInt();
        if (n==1) {
            System.out.println("Sum of two number is = "+(a+b));
        }
        if (n==2) {
            System.out.println("Substraction of two number is = "+(a-b));
        }
        if (n==3) {
            System.out.println("Multiplication of two number is = "+(a*b));
        }
        if (n==4) {
            System.out.println("Division of two number is = "+(a/b));
        }
        sc.close();
    }
}

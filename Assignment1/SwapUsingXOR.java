package Assignment1;

import java.util.Scanner;

public class SwapUsingXOR {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of A:- ");
        int a=sc.nextInt();
        System.out.print("Enter Value of B:- ");
        int b=sc.nextInt();

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After swap:");
        System.out.println("A = " + a);
        System.out.println("B = " + b);
        sc.close();
    }
}


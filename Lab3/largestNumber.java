package Lab3;

import java.util.Scanner;

public class largestNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number :- ");
        int a = sc.nextInt();
        System.out.print("Enter Second number :- ");
        int b = sc.nextInt();
        System.out.print("Enter Third number :- ");
        int c = sc.nextInt();
        sc.close();

        int Largest=(a>b)?((a>c)?(a):(c)):((b>c)?(b):(c));
        
        System.out.println("Largest number form given three number is :- "+(Largest));
    }
}

package Lab4;

import java.util.Scanner;

public class maximum {
    public static void large(int n1,int n2,int n3) {
        int max=(n1>n2)?((n1>n3)?(n1):(n3)):((n2>n3)?(n2):(n3));
        System.out.println("Maximum number form given three is :- "+(max));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number :- ");
        int n1 = sc.nextInt();
        System.out.print("Enter second number :- ");
        int n2 = sc.nextInt();
        System.out.print("Enter third number :- ");
        int n3 = sc.nextInt();

        sc.close();
        large(n1,n2,n3);
    }
}

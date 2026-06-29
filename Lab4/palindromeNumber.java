package Lab4;

import java.util.Scanner;

public class palindromeNumber {

    public static void palindrome(int n){

        int rev=0;
        while (n!=0) {
            rev = rev*2 + n%10;
            n=n/10;
        }

        if (n==rev) {
            System.out.println("Given number is palindrome");
        }
        else{
            System.out.println("Given number is not palindrome");
        }

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter any number :- ");
        int n = sc.nextInt();
        palindrome(n);
        sc.close();

    }
    
}

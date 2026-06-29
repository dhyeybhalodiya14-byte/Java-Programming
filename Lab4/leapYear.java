package Lab4;

import java.util.Scanner;

public class leapYear {

    public static void leap(int n){
        if ((n%4==0)&&(n%100!=0)||(n%400==0)) {
            System.out.println("Given year is leap year");
        }
        else{
            System.out.println("Given year is non leap year");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any year to find leap or not :- ");
        int n = sc.nextInt();
        sc.close();
        leap(n);
    }
    
}

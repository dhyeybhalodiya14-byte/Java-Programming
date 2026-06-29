package Lab4;

import java.util.Scanner;

public class oddEven {
    public static void oe(int n){
        if(n%2==0){
            System.out.println("Given number is Even");
        }
        else{
            System.out.println("Given number is Odd");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter any number you want to :- ");
        int n = sc.nextInt();
        
        sc.close();
        oe(n);
        
    }
}

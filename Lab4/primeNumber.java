package Lab4;

import java.util.Scanner;

public class primeNumber {

    public static void prime(int n){
        int flag=1;
        for(int i=2; i<n ; i++){
            if (n%i==0) {
                flag=0;
                break;
            }
        }

        if (flag==1) {
            System.out.println("Given number is PRIME");
        }
        else{
            System.out.println("Given number is  NOT_PRIME");
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter any number you want to :- ");
        int n = sc.nextInt();

        sc.close();
        prime(n);
    }
}

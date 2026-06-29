package Lab5;

import java.util.Scanner;

public class sumArray {
    public static int arrays(int [] array){

        int sum=0;
        for (int i=0; i<5 ; i++) {
            sum=sum+array[i];
        }
        return sum;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] array = new int [5];
        for(int i=0; i<5 ; i++){
            System.out.print("Enter elements"+(i+1)+" :- ");
            array[i] = sc.nextInt();
        }
        sc.close();
        int totalSum = arrays(array);
        System.out.println("Sum of all elements of an array is :- "+(totalSum));
    }
}
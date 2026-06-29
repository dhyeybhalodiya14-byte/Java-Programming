package Lab5;

import java.util.Arrays;
import java.util.Scanner;

public class usingPivot {
    public static int[] arrangment(int [] array){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your pivot value :- ");
        int pivot = sc.nextInt();
        for (int j = 0; j < pivot; j++) {
            int temp = array[0];
            for (int i = 0; i < array.length-1; i++) {
                array[i] = array[i+1];
            }
            array[array.length-1] = temp;
        }
        sc.close();
        return array;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i=0;
        System.out.print("Enter your array length :- ");
        int n = sc.nextInt();
        int [] array = new int[n];
        for (i = 0; i < array.length; i++) {
            System.out.print("Enter your element number "+(i+1)+" :- " );
            array[i] = sc.nextInt();
        }
        System.out.println("Entered array is :- "+Arrays.toString(array));
        int[] pivotedArray = arrangment(array);
        System.out.print("After pivot array is :-"+ Arrays.toString(pivotedArray));
        sc.close();
    }
}

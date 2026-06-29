package Lab5;

import java.util.Arrays;
import java.util.Scanner;

public class copyArray {
    public static int[] copy(int [] array){
        int[] copy = new int[array.length];
        for (int i = 0; i < array.length; i++) {
           copy[i] = array[i];
        }
        return copy;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] array = new int[5];
        for (int i = 0; i < array.length; i++) {
            System.out.print("Enter elements"+(i+1)+" :- ");
            array[i]=sc.nextInt();
        }
        sc.close();
        int[] copyofArray = copy(array);
        System.out.print("Copy array to another array is :-" + Arrays.toString(copyofArray));
    }
}

// Name:-Bhalodiya Dhyey 
// Enrolment number :- 25010101018
//Assignment_Number:- 3 (ARRAYS)
package Assignment3;

import java.util.Arrays;
import java.util.Scanner;

public class arrays {
    public static void main(String[] args) {
        int[] array = new int[5];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter element" + (i + 1) + ":- ");
            array[i] = sc.nextInt();
        }
        sc.close();
        int totalSum = sumArray(array);
        System.out.println("Sum of the all elements :- " + (totalSum));

        int totalMulti = multiArray(array);
        System.out.println("Multiplication of the all elements :- " + (totalMulti));

        reverseArray(array);
        System.out.println("Reversed Array: " + (Arrays.toString(array)));

        float avg = averageArray(array);
        System.out.println("Average of an Array :- " + (avg));

        int max = largestElementArray(array);
        System.out.println("Maximum number from array is :- " + (max));

        int min = smallestElementArray(array);
        System.out.println("Minimum number from array is :- " + (min));

        sortArray(array);
        System.out.println("Reversed Array: " + (Arrays.toString(array)));

    }

    public static int sumArray(int[] array) {
        int sum = 0;

        for (int i = 0; i < array.length; i++) {
            sum = sum + array[i];
        }
        return sum;
    }

    public static int multiArray(int[] array) {
        int multi = 1;

        for (int i = 0; i < array.length; i++) {
            multi = multi * array[i];
        }
        return multi;
    }

    public static void reverseArray(int[] array) {
        int length = array.length - 1;
        int i = 0;
        while (i < length) {
            int temp = array[i];
            array[i] = array[length];
            array[length] = temp;
            i++;
            length--;
        }
    }

    public static float averageArray(int[] array) {
        int sum = 0;
        float avg = 0;

        for (int i = 0; i < 5; i++) {
            sum = sum + array[i];
        }
        avg = sum / 5;
        return avg;
    }

    public static int largestElementArray(int[] array) {
        int ans = 0;
        int max = 0;
        for (int i = 0; i < 5; i++) {
            ans = (array[i] > max) ? (array[i]) : (max);
            max = ans;
        }
        return max;

    }

    public static int smallestElementArray(int[] array) {
        int ans;
        int min = array[0];
        for (int i = 0; i < 5; i++) {
            ans = (array[i] < min) ? (array[i]) : (min);
            min = ans;
        }
        return min;

    }

    public static void sortArray(int[] array) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < array.length - 1 - i; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }

    }

}
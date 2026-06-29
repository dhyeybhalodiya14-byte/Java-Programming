package Lab6;

import java.util.Scanner;

class Array {
    int[] arr = new int[5];

    void SortArray(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp;
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.println("Sorted array is : ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    void SearchEle(int key) {
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            if (key == arr[i]) {
                System.out.println(key + " is found at index : " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Element not found !!!");
        }
    }

    void SumArray() {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println("sum of elements is : " + sum);
    }

    void AvgArray() {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        double avg = sum / 5.0;
        System.out.println("Avg of elements is : " + avg);
    }
}

public class ArrayOp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Array a = new Array();

        System.out.println("enter elements for array : ");
        for (int i = 0; i < a.arr.length; i++) {
            a.arr[i] = sc.nextInt();
        }

        a.SortArray(a.arr);
        System.out.print("enter the element you want to search : ");
        int key = sc.nextInt();
        a.SearchEle(key);
        a.SumArray();
        a.AvgArray();

        sc.close();
    }
}
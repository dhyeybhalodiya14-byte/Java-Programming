package Lab5;

import java.util.Scanner;

public class avgofArray {

    public static float arrays(int [] array){

        float sum=0 ; float avg=0;
        for (int i=0; i<5 ; i++) {
            sum=sum+array[i];
        }
        avg=(float)(sum/array.length);
        return avg;

    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] array = new int [5];
        for(int i=0; i<5 ; i++){
            System.out.print("Enter elements"+(i+1)+" :- ");
            array[i] = sc.nextInt();
        }
        sc.close();
        float avg = arrays(array);
        System.out.println("Avg of all elements of an array is :- "+(avg));
    }

}

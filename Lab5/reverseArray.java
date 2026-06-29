package Lab5;

import java.util.Arrays;
import java.util.Scanner;

public class reverseArray {
    public static void reverse(int [] array){
        int length = array.length-1;
        for(int i=0; i<length; i++){
            int temp = array[i];
            array[i] = array[length];
            array[length] = temp;
            length--;
        }

    }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int [] array = new int[5];
            for(int i=0; i<5 ; i++){
                System.out.print("Enter elements"+(i+1)+" :- ");
                array[i]=sc.nextInt();
            }
            sc.close();
            reverse(array);
            System.out.print("reverse array :-"+(Arrays.toString(array)));
        }

}

package Lab3;

import java.util.Scanner;

public class fahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Fahrenheit :- ");
        float f = sc.nextFloat();
        float c=f-32*5/9;
        System.out.println("Convert temperature from Fahrenheit to Celsius :- "+(c));

        sc.close();
    }
}

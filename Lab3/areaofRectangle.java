package Lab3;

import java.util.Scanner;

public class areaofRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter smallest side of rectangle :- ");
        double a = sc.nextDouble();
        System.out.print("Enter biggest side of rectangle :- ");
        double b = sc.nextDouble();

        System.out.println("Area of rectangle is = "+(a*b));
        sc.close();
    }
}

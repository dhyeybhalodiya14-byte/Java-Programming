package Assignment1;

import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter used units");
        int u = sc.nextInt();
        int bill = 0;
        if (u <= 100) {
            bill = u * 5;
        } else if (u <= 200) {
            bill = (100 * 5) + ((u - 100) * 7);
        } else {
            bill = (100 * 5) + (100 * 7) + ((u - 200) * 10);
        }
        System.out.print("Electricity bill is:" + bill);
        sc.close();
    }
}
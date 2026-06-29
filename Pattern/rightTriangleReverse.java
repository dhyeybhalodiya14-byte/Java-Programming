package Pattern;

import java.util.Scanner;

public class rightTriangleReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number you want :- ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            for (int k = 0; k <= i-1; k++) {
                System.out.print(" ");
            }
            for (int j = n-1; j >=i; j--) {
                System.out.print("*");
            }
            System.out.println();
        }
    sc.close();

    }

}

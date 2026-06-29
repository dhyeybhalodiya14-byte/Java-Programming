package Pattern;

import java.util.Scanner;

public class hollowDimond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number you want :- ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            for (int k = 0; k < n-1-i; k++) {
                System.out.print(" ");
            }
            for (int j = 0; j <= i; j++) {
                if (j==n || j==i || j==n-1 || j==0) {
                    System.out.print("* ");
                }
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
        for (int i = 1; i < n; i++) {
            for (int k = 0; k <= i-1; k++) {
                System.out.print(" ");
            }
            for (int j = n-1; j >= i; j--) {
                if (j==i || j==n-1 || j==0) {
                    System.out.print("* ");
                }
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    sc.close();
    }

}

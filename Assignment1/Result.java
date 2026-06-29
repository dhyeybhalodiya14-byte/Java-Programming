package Assignment1;

import java.util.Scanner;

public class Result {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks out of 100 in subject1:-");
        int s1 = sc.nextInt();

        System.out.print("Enter marks out of 100 in subject2:-");
        int s2 = sc.nextInt();

        System.out.print("Enter marks out of 100 in subject3:-");
        int s3 = sc.nextInt();

        double percentage = 0;

        if (s1 >= 40 && s2 >= 40 && s3 >= 40) {
            System.out.print("Student is passed in Exam");

            percentage = (s1 + s2 + s3) * 100.0 / 300;
            System.out.print("Percentage scored by student is: " + percentage);

            if (percentage > 90) {
                System.out.print("Grade is A+");
            } else if (percentage > 80) {
                System.out.print("Grade is A");
            } else if (percentage > 70) {
                System.out.print("Grade is B+");
            } else if (percentage > 60) {
                System.out.print("Grade is B");
            } else if (percentage > 50) {
                System.out.print("Grade is C");
            } else {
                System.out.print("Passed");
            }
        } else {
            System.out.print("Student is failed");
        }

        sc.close();
    }
}

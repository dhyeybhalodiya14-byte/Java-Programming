package Lab4;

import java.util.Scanner;

public class studentResult {
    public static void result(double percentage){

        if (percentage > 90) {
            System.out.println("Grade is A+");
        } else if (percentage > 80) {
            System.out.println("Grade is A");
        } else if (percentage > 70) {
            System.out.println("Grade is B+");
        } else if (percentage > 60) {
            System.out.println("Grade is B");
        } else if (percentage > 50) {
            System.out.println("Grade is C");
        }
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter marks out of 100 in subject1:-");
        int s1 = sc.nextInt();
        
        System.out.print("Enter marks out of 100 in subject2:-");
        int s2 = sc.nextInt();
        
        System.out.print("Enter marks out of 100 in subject3:-");
        int s3 = sc.nextInt();
        
        sc.close();
        
        if (s1 >= 40 && s2 >= 40 && s3 >= 40) {
            System.out.println("Student is passed in Exam");
        } 
        else {
            System.out.println("Student is failed");
        }

        double percentage = 0;
        
        result(percentage);
        percentage = (s1 + s2 + s3) * 100.0 / 300;
        System.out.println("Percentage scored by student is: " + percentage);
        
    }
}

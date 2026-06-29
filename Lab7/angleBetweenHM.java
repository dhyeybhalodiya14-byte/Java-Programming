package Lab7;

import java.util.Scanner;

class angleHM{
    int hour;
    int minute;

    angleHM(int h,int m){
        hour = h;
        minute = m;
    }

    void calculateAngle(){
        int Angle_hour = 30*(hour) + (minute)/2 ;
        int Angle_min = 6*minute;

        int angle = Math.abs(Angle_min - Angle_hour) ;

        angle = Math.min(360-angle,angle);

        System.out.println("Angle between hour-hand and minute-hand is :- "+(angle));
    }
}

public class angleBetweenHM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter hour & minute :- ");
        angleHM a = new angleHM(sc.nextInt(),sc.nextInt());
        a.calculateAngle();
        sc.close();
    }
}

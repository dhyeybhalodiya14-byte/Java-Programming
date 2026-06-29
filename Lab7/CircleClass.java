package Lab7;

import java.util.Scanner;

class circleArea{
    double radius;

    circleArea(double r){
        radius = r; 
    }

    void CalcuArea(){
         System.out.println("Area of circle is :- "+((Math.PI)*radius*radius));
    }
}

public class CircleClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter radius of circle :- ");
        circleArea c = new circleArea(sc.nextDouble());
        c.CalcuArea();
        sc.close();
    }
}

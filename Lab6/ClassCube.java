package Lab6;

import java.util.Scanner;

class Cube{
    double height;
    double width;
    double depth;

    public void setter(double h, double w, double d){
        height = h;
        width = w;
        depth = d;
    }

    public void getter(){

        System.out.println(volume());
    }

    double volume(){
        return height*width*depth;
    }
}

class ClassCube {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cube c1 = new Cube();
        Cube c2 = new Cube();
        System.out.print("Enter h,w,d for cube1 :- ");
        c1.setter(sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        System.out.print("Enter h,w,d for cube2 :- ");
        c2.setter(sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        sc.close();
        
        System.out.println("Volumn of Cub1 :- "+c1.volume());
        System.out.println("Volumn of Cub2 :- "+c2.volume());
    }
}

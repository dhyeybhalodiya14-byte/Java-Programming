package Lab6;

import java.util.Scanner;

class studentInfo{
    String name;
    int roll_no;
    double SPI;
    String course;

    public void setter(String n, int r, double s, String c){
        name = n;
        roll_no = r;
        SPI = s;
        course = c;
    }

    public void getter(){
        System.out.println("Student name is :-"+name);
        System.out.println("Student roll number is :-"+roll_no);
        System.out.println("Stdent SPI is :-"+SPI);
        System.out.println("Student course is :-"+course);
        System.out.println();

    }
}

public class classStudent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        studentInfo s1 = new studentInfo();
        studentInfo s2 = new studentInfo();
        studentInfo s3 = new studentInfo();


        s1.setter("dhyey", 18, 8, "cse");
        s2.setter("jeel", 118, 7, "cse");
        s3.setter("dhamo", 108, 9, "cse");


        s1.getter();
        s2.getter();
        s3.getter();

        
        sc.close();
    }
}

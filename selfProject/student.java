

import java.util.Scanner;

class studentInfo {

    String name;
    int id;
    double CPI;

    studentInfo(String name,int id,double CPI ){
        this.name = name;
        this.id = id;
        this.CPI = CPI;
    }

    void printInformation(){
        System.out.println("Student name:- "+(name));
        System.out.println("Student id:- "+(id));
        System.out.println("Student CPI:- "+(CPI));
    }
    
}

public class student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        System.out.print("Enter student 1 name,ID & CPI :- ");
        studentInfo s1 = new studentInfo(sc.nextLine(), sc.nextInt(), sc.nextDouble());
        s1.printInformation();
        
        System.out.print("Enter student 1 name,ID & CPI :- ");
        studentInfo s2 = new studentInfo(sc.nextLine(), sc.nextInt(), sc.nextDouble());
        s2.printInformation();

        sc.close();
        
    }
}

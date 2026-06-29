package Lab6;

import java.util.Scanner;

class Details {
    String name;
    String title;
    double salary;

    void setter(String n, String t, double s){
        name = n;
        title = t;
        salary = s;
    }
    void getter(){
        System.out.println("Name : "+name+" Job Title : "+title+" Salary : "+salary);
    }
    void UpdateS(double increment){
        salary += increment;
    }
}
public class EmployeeDetails{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Details d1 = new Details();
        System.out.println("enter Name, Job Title and Salary for employee 1 : ");
        d1.setter(sc.next() , sc.next(), sc.nextDouble());

        Details d2 = new Details();
        System.out.println("enter Name, Job Title and Salary for employee 2 : ");
        d2.setter(sc.next() , sc.next() , sc.nextDouble());

        Details d3 = new Details();
        System.out.println("enter Name, Job Title and Salary for employee 3 : ");
        d3.setter(sc.next() , sc.next() , sc.nextDouble());

        System.out.println("Employee Details");
        d1.getter();
        d2.getter();
        d3.getter();

        System.out.println("enter salary increment : ");
        d1.UpdateS(sc.nextDouble());
        System.out.println("updated employee details : ");
        d1.getter();

        System.out.println("enter salary increment : ");
        d2.UpdateS(sc.nextDouble());
        System.out.println("updated employee details : ");
        d2.getter();

        System.out.println("enter salary increment : ");
        d3.UpdateS(sc.nextDouble());
        System.out.println("updated employee details : ");
        d3.getter();

        sc.close();
    }
}

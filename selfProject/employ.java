

import java.util.Scanner;

class employInfo{
    int employID;
    double salary;
    private int pin;

    //setter method
    public void setEmployID(int e){
        employID = e;
    }
    public void setSalary(int s){
        salary = s;
    }
    public void setPin(int p){
        pin = p;
    }

    //getter method
    public int getEmployID(){
        return employID;
    }
    public double getSalary(){
        return salary;
    }
    public int getPin(){
        return pin;
    }

}

public class employ {
    public static void main(String[] args) {
        employInfo E1 = new employInfo();

        E1.setEmployID(250101018);
        E1.setSalary(50000);
        E1.setPin(1111);

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your I'D :- ");
        int inputEmployID = sc.nextInt();

        System.out.print("Enter your PIN :- ");
        int inputPin = sc.nextInt();

        if (inputEmployID == E1.getEmployID() && inputPin == E1.getPin()) {
            System.out.println("Employ I'd :- "+E1.getEmployID());
            System.out.println("Employ salary :- "+E1.getSalary());
        }
        else{
            System.out.println("Invalid PIN or I'D.....\nPlease check it twice....");
        }
        sc.close();
    }
}

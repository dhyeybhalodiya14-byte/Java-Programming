// Name:-Bhalodiya Dhyey 
// Enrollmentnumber:-25010101018
package Assignment4;

import java.util.Scanner;

class BankAccount {
   
    int acc_no;
    double balance;
    private int pin; // Private as requested


    //Setter_Method
    public void setAccNo(int a) {
        acc_no = a;
    }

    public void setBalance(double b) {
        balance = b;
    }

    public void setPin(int p) {
        pin = p;
    }


    //Getter_Method
    public int getAccNo() {
        return acc_no;
    }

    public double getBalance() {
        return balance;
    }

    public int getPin() {
        return pin;
    }
}

public class BankApp {
    public static void main(String[] args) {
        
        BankAccount B1 = new BankAccount();

        B1.setAccNo(123456);
        B1.setBalance(50000.345);
        B1.setPin(1234);
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        int inputAccNo = sc.nextInt();

        System.out.print("Enter PIN: ");
        int inputPin = sc.nextInt();

        if (inputAccNo == B1.getAccNo() && inputPin == B1.getPin()) {

            System.out.println("Account Number: " + B1.getAccNo());
            System.out.println("Current Balance: " + B1.getBalance());

        } 
        else {
            System.out.println("Invalid PIN or Account Number.\nPlease check it twice.");
        }

        sc.close();
    }
}
package Lab6;

import java.util.Scanner;

class Account{

    int accNum;
    String accType;
    double balance;
    
    void setter(int n, String t, double b){
        accNum = n;
        accType = t;
        balance = b;
    }

    void getter(){
        System.out.println(accNum+" : "+accType+" : "+balance);
    }
}

public class BankDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account a1 = new Account();
        Account a2 = new Account();
        Account a3 = new Account();

        System.out.println("Enter account details for student 1 : ");
        a1.setter(sc.nextInt(), sc.next(), sc.nextDouble());
        System.out.println("Enter account details for student 2 : ");
        a2.setter(sc.nextInt(), sc.next(), sc.nextDouble());
        System.out.println("Enter account details for student 3 : ");
        a3.setter(sc.nextInt(), sc.next(), sc.nextDouble());

        System.out.println("Details of bank for Sutdent 1 : ");
        a1.getter();
        System.out.println("Details of bank for Sutdent 2 : ");
        a2.getter();
        System.out.println("Details of bank for Sutdent 3 : ");
        a3.getter();

        sc.close();
    }
}
import java.util.Scanner;
abstract class BankAccount{
    double balance;
    BankAccount(double balance){
        this.balance = balance;
    }
    abstract void deposit(double amount);
    abstract void withdraw(double amount);
}
class SavingAccount extends BankAccount{
    SavingAccount(double balance) {
        super(balance);
    }
    public void deposit(double amount){
        balance += amount;
        disp();
    }
    public void withdraw(double amount){
        if(balance>=5000){
            balance -= amount;
        }
        else{
            System.out.println("Your Balance is Too Low !!");
        }
        disp();
    }
    void disp(){
        System.out.println("Current Balance: "+balance);
    }
}
class CurrentAccount extends BankAccount{
    CurrentAccount(double balance){
        super(balance);
    }
    public void deposit(double amount){
        balance += amount;
        disp();
    }
    public void withdraw(double amount){
        if(amount<=balance){
            balance-=amount;
        }
        else{
            System.out.println("Your Balance if too LOW !!");
        }
        disp();
    }
    void disp(){
        System.out.println("Current balance: "+balance);
    }
}

public class A2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount acc;

        System.out.print("Enter : (1) for Saving Account  and (2)Current Account: ");
        int accType=sc.nextInt();

        System.out.print("Enter intial balance: ");
        double balance = sc.nextDouble();

        if(accType==1){
            acc=new SavingAccount(balance);
        }
        else{
            acc=new CurrentAccount(balance);
        }

        System.out.println("Enter : (1) for Deposit and (2) for Withdraw : ");
        int j = sc.nextInt();
        if(j==1){
            System.out.print("Enter amount of Deposit: ");
            acc.deposit(sc.nextDouble());
        }
        else if(j==2){
            System.out.print("Enter amount of Withdraw: ");
            acc.withdraw(sc.nextDouble());
        }
        else{
            System.out.println("Enter valid input");
        }
        sc.close();
    }
}
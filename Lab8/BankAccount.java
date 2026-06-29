package Lab8;

class Account {

    private int acc_no;
    private double balance;

    private static String bankName;
    private static double interestRate;

    public Account(int acc_no, double balance){
        this.acc_no = acc_no;
        this.balance = balance;
    }

    public static void setBankName(String bankName){
        Account.bankName = bankName;
    }

    public static String getBankName(){
        return bankName;
    }

    public static void setInterestRate(double interestRate){
        Account.interestRate = interestRate;
    }

    public static double getInterestRate(){
        return interestRate;
    }

    public void displayAccountInfo(){
        System.out.println("Account:- "+acc_no+"Balance:- "+balance+"BankName:- "+bankName+"InterestRate:- "+interestRate);
    }
    
}

public class BankAccount {
    public static void main(String[] args) {
        
        Account.setBankName("Global Vision Bank ");
        Account.setInterestRate(3.5);

       Account acc1 = new Account(0, 0);
       Account acc2 = new Account(0, 0);
       Account acc3 = new Account(0, 0);

       
        System.out.println("Bank Account Details");
        acc1.displayAccountInfo();
        acc2.displayAccountInfo();
        acc3.displayAccountInfo();

        
        acc1.displayAccountInfo();
        acc2.displayAccountInfo();
        acc3.displayAccountInfo();
    }
}

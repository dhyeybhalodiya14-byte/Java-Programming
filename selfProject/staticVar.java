

import java.util.Scanner;

class Bank{
    int acc_no;
    double balance;
    static String bankNm="ICICI";

    Bank(int acc_no,double balance){
        this.acc_no = acc_no;
        this.balance = balance;
    }

    void disp(){
        System.out.println(acc_no+" :: "+balance+" :: "+bankNm);
    }
}

public class staticVar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your acc_no & balance in a row :- ");
        Bank cust1 = new Bank(sc.nextInt(), sc.nextDouble());
        System.out.print("Enter your acc_no & balance in a row :- ");
        Bank cust2 = new Bank(sc.nextInt(), sc.nextDouble());

        Bank.bankNm = "DU_ICICI";

        cust1.disp();
        cust2.disp();

        sc.close();
    }
}

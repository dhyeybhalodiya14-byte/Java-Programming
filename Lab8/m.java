// package Lab8;

// class BankAccount {
//     // Instance variables (unique to each object)
//     private String accountNo;
//     private double balance;

//     // Static variables (shared by all objects)
//     private static String bankName;
//     private static double interestRate;

//     // Constructor
//     public BankAccount(String accountNo, double balance) {
//         this.accountNo = accountNo;
//         this.balance = balance;
//     }

//     // Static methods to get and set static variables
//     public static void setBankName(String name) {
//         bankName = name;
//     }

//     public static String getBankName() {
//         return bankName;
//     }

//     public static void setInterestRate(double rate) {
//         interestRate = rate;
//     }

//     public static double getInterestRate() {
//         return interestRate;
//     }

//     // Method to display individual account details
//     public void displayAccountInfo() {
//         System.out.println("Account No: " + accountNo + 
//                            " | Balance: $" + balance + 
//                            " | Bank: " + bankName + 
//                            " | Rate: " + interestRate + "%");
//     }
// }

// public class m {
//     public static void main(String[] args) {
//         // Setting static variables using the class name
//         BankAccount.setBankName("Global Vision Bank");
//         BankAccount.setInterestRate(3.5);

//         // Creating three BankAccount objects
//         BankAccount acc1 = new BankAccount("GVB001", 1500.00);
//         BankAccount acc2 = new BankAccount("GVB002", 2750.50);
//         BankAccount acc3 = new BankAccount("GVB003", 500.25);

//         // Printing details
//         System.out.println("--- Bank Account Details ---");
//         acc1.displayAccountInfo();
//         acc2.displayAccountInfo();
//         acc3.displayAccountInfo();

//         // Demonstrating that changing a static variable affects all instances
//         System.out.println("\nUpdating interest rate for the entire bank...");
//         BankAccount.setInterestRate(4.0);
        
//         acc1.displayAccountInfo();
//         acc2.displayAccountInfo();
//         acc3.displayAccountInfo();
//     }
// }
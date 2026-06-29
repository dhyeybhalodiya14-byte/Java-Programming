import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your first number :- ");
        double a = sc.nextDouble();

        System.out.print("Enter your second number :- ");
        double b = sc.nextDouble();

        System.out.print("Enter your oprators :- ");
        String op = sc.next();

        double result=0;
        boolean valid = true;

        switch (op) {
            case "+":
                result = a+b;
                break;

            case "-":
                result = a-b;
                break;

            case "*":
                result = a*b;
                break;

            case "/":
                if (b!=0) {
                    result = a/b;
                }else{
                    System.out.println("Invalid");
                    valid = false ;
                }
                break;

            case "%":
                if (b!=0) {
                    result = a%b;
                }else{
                    System.out.println("Invalid");
                    valid = false ;
                }
                break;
        
            default:
                System.out.println("Invalid input opreator");
                valid = false ;
                break;

        }

        if (valid) {
            System.out.println("Result :- "+result);
        }

        sc.close();
    }
}

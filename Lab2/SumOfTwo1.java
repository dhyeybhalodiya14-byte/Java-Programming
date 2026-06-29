import java.util.Scanner;
public class SumOfTwo1 {

    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print("enter first num = ");
      int i = sc.nextInt();
      System.out.print("enter second num = ");
      int j=sc.nextInt();
      System.out.println("Sum of i & j="+(i+j));

      sc.close();
    }
}

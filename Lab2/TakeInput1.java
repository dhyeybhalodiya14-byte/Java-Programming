import java.util.Scanner;

public class TakeInput1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();
        double j = sc.nextDouble();
        float k = sc.nextFloat();

        System.out.println("Integer= "+i);
        System.out.println("Double= "+j);
        System.out.println("Float= "+k);
        sc.close();
    }
}

import java.util.Scanner;
public class Convertmeterintofeet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your meter= ");
        float f=sc.nextFloat();
        double feet = f * 3.28;
        System.out.println("Converted into feet = "+feet);
        sc.close();
    }
}
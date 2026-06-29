package Lab5;

public class streamPattern {
    public static void main(String[] args) {
        char c[] = {'S','t','r','e','a','m'};
        for (int i = 0; i < c.length ; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(c[j] );
            }
            System.out.print("\n");
        }
    }
}

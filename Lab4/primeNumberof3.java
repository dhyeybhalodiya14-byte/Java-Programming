package Lab4;

public class primeNumberof3 {
    
    public static void prime(int n){
        int flag=1;
        for(int i=2; i<n ; i++){
            if (n%i==0) {
                flag=0;
                break;
            }
        }
        if (flag==1) {
            System.out.println("This is PRIME number :- "+n);
        }
    }
    public static void main(String[] args) {
        int n;
        for(n=100;n<1000;n++){
            prime(n);
        }
    }


}

public class vowelandconsonant {

    public static void main(String[] args) {
            String s=(args[0]);
            char ch=s.charAt(0);
            if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
                
                System.out.println("Entered number is Vowel");
            }
            else{
                System.out.println("Entered number is consonant");
            }
    }
}
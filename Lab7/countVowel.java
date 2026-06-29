package Lab7;

import java.util.Scanner;

class sentence{
    int vowelA;
    int vowelE;
    int vowelI;
    int vowelO;
    int vowelU;

    void is_vowel(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any sentence u want to :- ");
        while (true) {
            String sentence =  sc.nextLine();
        if (sentence.equals("quit")) {
            break;
        }
        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);
            if (ch=='A' || ch=='a') {
                vowelA++;
            }
            else if (ch == 'E' || ch =='e') {
                vowelE++;
            }
            else if (ch == 'O' || ch =='o') {
                vowelO++;
            }
            else if (ch == 'I' || ch =='i') {
                vowelI++;
            }
            else if (ch == 'U' || ch =='u') {
                vowelU++;
            }
        }
        }
        System.out.println("No of 'A' :- "+vowelA);
        System.out.println("No of 'E' :- "+vowelE);
        System.out.println("No of 'I' :- "+vowelI);
        System.out.println("No of 'O' :- "+vowelO);
        System.out.println("No of 'U' :- "+vowelU);
        sc.close();
    }
}

public class countVowel {
   public static void main(String[] args) {
    sentence s1 = new sentence();
    s1.is_vowel();
   }
}

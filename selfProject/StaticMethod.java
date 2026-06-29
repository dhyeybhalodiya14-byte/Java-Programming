// import java.util.Scanner;

// class Admission{
    
//     String name;
//     String branch;
//     static int total_student=0;

//     Admission(String name, String branch){
//         this.name = name;
//         this.branch = branch;
//         total_student++;
//     }

//     static void dispAdmission(){//Static method
//         System.out.println("Total number of student took admission :- "+total_student);
//     }
// }

// public class StaticMethod {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter your name & branch :- ");
//         Admission s1= new Admission(sc.nextLine(), sc.nextLine());
//         System.out.print("Enter your name & branch :- ");
//         Admission s2 = new Admission(sc.nextLine(), sc.nextLine());
//         System.out.print("Enter your name & branch :- ");
//         Admission s3 = new Admission(sc.nextLine(), sc.nextLine());
        
//         // s1.dispAdmission();
//         // s2.dispAdmission();
//         // s3.dispAdmission();
        
//         Admission.dispAdmission();
        
//         sc.close();
//     }
//     static{
    
//         Admission.total_student=0;
//         Admission.dispAdmission();
//         System.out.println("Welcome to ***DU");
//     }
// }
// //Static Block

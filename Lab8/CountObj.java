package Lab8;

class Admission {

    String name;
    String branch_name;
    static int total_student;

    Admission(String name,String branch_name){
        this.name=name;
        this.branch_name=branch_name;
        total_student++;
    }

    static void dispAdmission(){
        System.out.println("Total number of student took admission :- "+total_student);
    }
}

public class CountObj {
    public static void main(String[] args) {
        // Admission s1 = new Admission("xyz","cse");
        // Admission s2 = new Admission("xyz","cse");
        // Admission s3 = new Admission("xyz","cse");
        // Admission s4 = new Admission("xyz","cse");
        // Admission s5 = new Admission("xyz","cse");

        Admission.dispAdmission();

    }
}

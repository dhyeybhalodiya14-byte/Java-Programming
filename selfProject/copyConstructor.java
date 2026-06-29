

class Student {

    String name;
    int batch_code;
    String uniName;

    Student(String name, int batch_code, String uniName){
        this.name=name;
        this.batch_code=batch_code;
        this.uniName=uniName;
    }

    Student(Student s){
        this.name=s.name;
        this.batch_code=s.batch_code;
        this.uniName=s.uniName;
    }

    void printInfo(){
        System.out.println(name+"::"+batch_code+"::"+uniName);
    }
    
}

public class copyConstructor {

    public static void main(String[] args) {
        Student s1 = new Student("Dhyey", 25018, "DU");
        Student s2 = new Student(s1);

        s1.printInfo();
        s2.printInfo();
        
    }

}

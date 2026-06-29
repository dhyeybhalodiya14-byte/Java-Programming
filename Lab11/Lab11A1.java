package Lab11;

interface A {
    int a = 10;
    void showA();
} 

interface a1 extends A{
    int b = 20;
    void showA1();
}


interface a2 extends A{
    int c = 30;
    void showA2();
}


interface a12 extends a1,a2{
    int d = 40;
    void showA12();
}

class Lab11A1 implements a12{
    public void showA(){
        System.out.println("Constant A:-"+a);
    }
    public void showA1(){
        System.out.println("Constant B:-"+b);
    }
    public void showA2(){
        System.out.println("Constant C:-"+c);
    }
    public void showA12(){
        System.out.println("Constant D:-"+d);
    }

    public static void main(String[] args) {
        Lab11A1 obj = new Lab11A1();
        obj.showA();
        obj.showA1();
        obj.showA2();
        obj.showA12();
    }

}

package Lab9;

class Base{

    int a=101;

    public Base(){
        System.out.println("This is base class");
    }

    public void display(){
        System.out.println("This is base class display");
    }

}

class Derived extends Base{

    public Derived(){
        super();
        System.out.println("This is derived class which is child of Base class");
    }

    public void display(){
        super.display();
        System.out.println("display form derived class");
        System.out.println(super.a);
    }

}

public class a3 {
    public static void main(String[] args) {
        Derived d1 = new Derived();
        d1.display();
    }
}

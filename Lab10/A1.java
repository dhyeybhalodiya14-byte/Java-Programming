abstract class Vegetable{
    String Vegcolor;
    public abstract String toString();
}
class Potato extends Vegetable{
    Potato(){
        super.Vegcolor="Yellow";
    }

    @Override
    public String toString(){
        return "Vegetable Name : Potato"+" "+ "Color: Vegcolor";
    }
}
class Brinjal extends Vegetable{
    Brinjal(){
        super.Vegcolor = "purple";
    }

    @Override
    public String toString(){
        return "Vegetable Name : Brinjal"+" "+"Color:"+ Vegcolor;
    }
}
class Tomato extends Vegetable{
    Tomato(){
        super.Vegcolor="Red";
    }

    @Override
    public String toString(){
        return "Vegetable Name : Tomato"+ " "+ "Color:"+ Vegcolor;
    }
}
public class A1 {
    public static void main(String[] args) {
        Vegetable v1 = new Potato();
        Vegetable v2 = new Brinjal();
        Vegetable v3 = new Tomato();

        System.out.println(v1);
        System.out.println(v2);
        System.out.println(v3);
    }
}
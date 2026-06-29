package Lab11;

interface Car{
    void moveForward();
    void moveBackward();
    void moveLeft();
    void moveRight();
    void applyBreak();
}

class Swift implements Car{

    public void moveForward(){
        System.out.println("\nMove Forward Swift");
    }
    public void moveBackward(){
        System.out.println("Move Backward Swift");
    }
    public void moveLeft(){
        System.out.println("Move Left Swift");
    }
    public void moveRight(){
        System.out.println("Move Right Swift");
    }
    public void applyBreak(){
        System.out.println("Apply Break Swift\n");
    }
    
}

class Thar implements Car{

    public void moveForward(){
        System.out.println("Move Forward Thar");
    }
    public void moveBackward(){
        System.out.println("Move Backward Thar");
    }
    public void moveLeft(){
        System.out.println("Move Left Thar");
    }
    public void moveRight(){
        System.out.println("Move Right Thar");
    }
    public void applyBreak(){
        System.out.println("Apply Break Thar");
    }

}

public class Lab11A4 {
    public static void main(String[] args) {
        Swift s = new Swift();
        Thar t = new Thar();

        s.moveForward();
        s.moveBackward();
        s.moveLeft();
        s.moveRight();
        s.applyBreak();

        t.moveForward();
        t.moveBackward();
        t.moveLeft();
        t.moveRight();
        t.applyBreak();
    }
}

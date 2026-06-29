package Lab11;

interface EventListener{
    void performEvent();
}

interface MouseListener extends EventListener{
    void mouseClicked();
    void mousePressed();
    void mouseRelesed();
    void mouseMoved();
    void mouseDraged();
}

interface KeyListener extends EventListener{
    void keyPressed();
    void keyReleased();
}

class Lab11A2 implements MouseListener,KeyListener {
    public void performEvent(){
        System.out.println("Perform Event");
    }
    public void mouseClicked(){
        System.out.println("Mouse Clicked");
    }
    public void mousePressed(){
        System.out.println("Mouse Pressed");
    }
    public void mouseRelesed(){
        System.out.println("Mouse Relesed");
    }
    public void mouseMoved(){
        System.out.println("Mouse Moved");
    }
    public void mouseDraged(){
        System.out.println("Mouse Drage");
    }
    public void keyPressed(){
        System.out.println("Key Pressed");
    }
    public void keyReleased(){
        System.out.println("Key Released");
    }

    public static void main(String[] args) {
        Lab11A2 obj = new Lab11A2();
        obj.performEvent();
        obj.mouseClicked();
        obj.mousePressed();
        obj.mouseRelesed();
        obj.mouseMoved();
        obj.mouseDraged();
        obj.keyPressed();
        obj.keyReleased();
    }
}

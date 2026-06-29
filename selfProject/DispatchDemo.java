class Phone {
    void call() {
        System.out.println("Phone is calling...");
    }
}

class SmartPhone extends Phone {
    @Override
    void call() {
        System.out.println("Calling via WhatsApp Video...");
    }
}

public class DispatchDemo {
    public static void main(String[] args) {
        // The Trick: Parent reference = Child object
        Phone myPhone = new SmartPhone(); 
        
        myPhone.call(); // Which one runs? SmartPhone's version!
    }
}
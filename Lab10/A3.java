abstract class Vehicle {
    abstract void startEngine();
    abstract void stopEngine();
}
class Car extends Vehicle {
    @Override
    void startEngine() {
        System.out.println("Car engine started with key ignition.");
    }
    @Override
    void stopEngine() {
        System.out.println("Car engine stopped.");
    }
}

class Motorcycle extends Vehicle {
    @Override
    void startEngine() {
        System.out.println("Motorcycle engine started with self-start or kick.");
    }
    @Override
    void stopEngine() {
        System.out.println("Motorcycle engine stopped.");
    }
}
public class A3 {
    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle bike = new Motorcycle();

        car.startEngine();
        car.stopEngine();

        System.out.println();

        bike.startEngine();
        bike.stopEngine();
    }
}

package Week2workshop;


class Vehicle {
    void start() {
        System.out.println("Vehicle started.");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car started.");
    }
}

public class Qno1 {
    public static void main(String[] args) {
        Car obj = new Car();
        obj.start();
    }
}

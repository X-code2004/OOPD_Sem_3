package Week2workshop;

abstract class Appliance {

    void turnOn() {
        System.out.println("Appliance is turned ON.");
    }

    abstract void operate();
}

class WashingMachine extends Appliance {

    @Override
    void operate() {
        System.out.println("Washing machine is washing clothes.");
    }
}

public class Qno8 {
    public static void main(String[] args) {
        WashingMachine wm = new WashingMachine();

        wm.turnOn();
        wm.operate();
    }
}
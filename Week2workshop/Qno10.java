package Week2workshop;

interface Swimable {
    void swim();
}

interface Flyables {
    void fly();
}

class Duck implements Swimable, Flyables {

    @Override
    public void swim() {
        System.out.println("Duck is swimming.");
    }

    @Override
    public void fly() {
        System.out.println("Duck is flying.");
    }
}

public class Qno10 {
    public static void main(String[] args) {
        Duck d = new Duck();

        d.swim();
        d.fly();
    }
}
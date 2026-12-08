package Week2workshop;

interface Flyable {
    void fly();
}

class Bird implements Flyable {
    public void fly() {
        System.out.println("Bird is flying.");
    }
}

class Animal {
    void eat() {
        System.out.println("Animal is eating.");
    }
}

class Eagle extends Animal implements Flyable {
    public void fly() {
        System.out.println("Eagle is flying.");
    }
}

public class Qno4 {
    public static void main(String[] args) {
        Eagle obj = new Eagle();

        obj.eat();
        obj.fly();
    }
}
package Week2workshop;

interface Runnable {
    void run();
}

class Carss implements Runnable {
    @Override
    public void run() {
        System.out.println("Car is running.");
    }
}

public class Qno9 {
    public static void main(String[] args) {
        Carss c = new Carss();
        c.run();
    }
}
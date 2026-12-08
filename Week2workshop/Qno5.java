package Week2workshop;

class Animals {

    Animals() {
        System.out.println("Animal created");
    }
}

class Dogs extends Animals {

    Dogs() {
        super();
        System.out.println("Dog created");
    }
}

public class Qno5 {
    public static void main(String[] args) {

        Dogs d = new Dogs();
    }
}

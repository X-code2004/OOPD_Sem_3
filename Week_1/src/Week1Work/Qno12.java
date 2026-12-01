package Week1Work;


public class Qno12 {
    private double width;
    private double height;
    public Qno12(double width, double height) {
        this.width = width;
        this.height = height;
    }
    @Override
    public String toString() {
        return "Rectangle [Width: " + width + ", Height: " + height + "]";
    }

    public static void main(String[] args) {
        Qno12 rect = new Qno12(10, 5);
        System.out.println(rect);
    }
}
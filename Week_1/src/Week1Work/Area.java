package Week1Work;

public class Area {
	public static void main (String[] args) {
		double a = 5.2;
		double b = 4.5;
		double c = 4;
		double s = (a+b+c)/2;
		double area = Math.sqrt(s*(s-a)*(s-b)*(s-c));
		System.out.println("Area of triangle is " + area);
		
	}

}

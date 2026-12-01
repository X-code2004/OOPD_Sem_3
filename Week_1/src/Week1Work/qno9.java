package Week1Work;
import java.util.Scanner;
public class qno9 {
	public static void main (String [] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter radius");
		double r = sc.nextDouble();
		double pi = 3.14;
		double area = pi * r * r;
		System.out.println("Area of circle is " + area);
		
	}

}

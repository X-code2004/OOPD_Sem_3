package Week1Work;
import java.util.Scanner;
public class Qno6 {
	public static void main (String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Temperature in Celcius");
		double celsius = sc.nextDouble();
		double fern = (celsius* 9/5 + 32);
		System.out.println("Your Temperature in Fahrenheit is " + fern);
		
	}

}

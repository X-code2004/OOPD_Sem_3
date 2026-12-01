package Week1Work;
import java.util.Scanner;

public class qno10 {
	public static void main (String [] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter cost");
		double c = sc.nextDouble();
		Scanner sc1 = new Scanner (System.in);
		System.out.println("Enter quantity");
		double q = sc1.nextDouble();
		double rate = c*q;
		System.out.println("total rate is" + rate);
		
	}

}
package Week1Work;

import java.util.Scanner;

public class Qno7 {
	public static void main (String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Priciple amount");
		double p = sc.nextDouble();
		Scanner sc1 = new Scanner(System.in);
		System.out.println("Enter Time period in years");
		double t = sc1.nextDouble();
		Scanner sc2 = new Scanner(System.in);
		System.out.println("Enter the rate");
		double r = sc2.nextDouble();
		double interest = (p * t * r)/100;
		System.out.println("Your Interest amount is " + interest);
		
	}

}

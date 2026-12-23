// Q: Find the GCD (HCF) of two positive integers.
package coding;

import java.util.Scanner;

public class Gcd {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first number: ");
		int num1 = sc.nextInt();
		System.out.println("Enter second number: ");
		int num2 = sc.nextInt();
		sc.close();
		
		if(num1<1 || num2<1) {
			System.out.println("Invalid number...");
			return;
		}
		
		while(num2!=0) {
			int rem = num1 % num2;
			num1 = num2;
			num2 = rem;
		}
		
		System.out.println(num1);
		
	}

}

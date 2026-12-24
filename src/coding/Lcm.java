// Q: Find the LCM of two positive integers.
package coding;

import java.util.Scanner;

public class Lcm {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first number: ");
		int num1 = sc.nextInt();
		System.out.println("Enter second number: ");
		int num2 = sc.nextInt();
		sc.close();
		
		long n1 = num1;
		long n2 = num2;
		
		if(num1<1 || num2<1) {
			System.out.println("Invalid number...");
			return;
		}
		
		while(num2!=0) {
			int rem = num1 % num2;
			num1 = num2;
			num2 = rem;
		}
		
		System.out.println((n1*n2)/num1);
		
	}

}

// Q: Check whether a given number is prime or not.
package coding;

import java.util.Scanner;

public class PrimeNum {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		sc.close();
		
		if(num<1) {
			System.out.println("Invalid number...");
			return;
		}
		else if(num==1) {
			System.out.println("Not prime");
			return;
		}
		
		for(int i=2; i*i<=num ; i++) {
			if(num%i==0) {
				System.out.println("Not prime");
				return;
			}
		}
		System.out.println("Prime");
	}
	
}

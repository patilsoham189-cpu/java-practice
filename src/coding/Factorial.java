// Q: Find the factorial of a non-negative integer N.
package coding;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		
		int fact = 1;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int N = sc.nextInt();
		sc.close();
		if(N<0) {
			System.out.println("Invalid number...");
			return;
		}
		else if(N==0) {
			System.out.println(fact);
			return;
		}
		
		for(int i=N; i>0; i--) {
			fact = fact*i;
		}
		System.out.println(fact);
	}
	
}

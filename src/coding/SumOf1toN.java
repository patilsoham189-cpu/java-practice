// Q: Calculate the sum of numbers from 1 to N.
package coding;

import java.util.Scanner;

public class SumOf1toN {

	public static void main(String[] args) {
		
		int sum = 0;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a positive number: ");
		int N = sc.nextInt();
		sc.close();
		if(N<1) {
			System.out.println("Invalid number...");
			return;
		}
		
		for(int i=1; i<=N; i++) {
			sum = sum + i;
		}
		System.out.println(sum);
	}
	
}

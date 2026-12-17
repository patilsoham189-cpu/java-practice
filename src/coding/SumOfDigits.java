// Q: Find the sum of digits of a positive integer.
package coding;

import java.util.Scanner;

public class SumOfDigits {

	public static void main(String[] args) {
		
		int sum = 0;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		sc.close();
		
		if(num<1) {
			System.out.println("Invalid number...");
			return;
		}
		
		while(num!=0) {
			
			int ld = num % 10;
			sum = sum + ld;
			num = num / 10;
			
		}
		
		System.out.println(sum);
		
	}
}

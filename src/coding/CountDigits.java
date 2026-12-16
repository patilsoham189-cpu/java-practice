// Q: Count the number of digits in a positive integer.
package coding;

import java.util.Scanner;

public class CountDigits {

	public static void main(String[] args) {
		
		int count = 0;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		long num = sc.nextLong();
		sc.close();
		
		if(num<1) {
			System.out.println("Invalid number...");
			return;
		}
		
		while(num!=0) {
			
			count = count + 1;
			num = num / 10;
			
		}
		
		System.out.println("Number of digits: "+count);
		
	}
}

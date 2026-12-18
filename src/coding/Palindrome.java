// Q: Check whether a given positive number is a palindrome.
package coding;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		
		int rev = 0;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		sc.close();
		
		if(num<1) {
			System.out.println("Invalid number...");
			return;
		}
		int temp = num;
		while(temp!=0) {
			
			int ld = temp % 10;
			rev = rev * 10 + ld;
			temp = temp / 10;
			
		}
		
		if(rev == num) {
			System.out.println("Palindrome");
		}
		else {
			System.out.println("Not palindrome");
		}
		
	}
}

// Q: Reverse the digits of a positive integer.
package coding;

import java.util.Scanner;

public class ReverseNum {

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
		else if(num<10) {
			System.out.println(num);
			return;
		}
		
		while(num!=0) {
			int ld = num % 10;
			rev = rev * 10 + ld;
			num = num / 10;
		}
		
		System.out.println(rev);
		
	}
	
}

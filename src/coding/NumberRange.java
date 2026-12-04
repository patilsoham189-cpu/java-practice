// Q: Check whether a number is positive, negative, or zero.
package coding;

import java.util.Scanner;

public class NumberRange {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		sc.close();
		
		if(num<0) {
			System.out.println("Negative");
		}
		else if(num==0) {
			System.out.println("Zero");
		}
		else {
			System.out.println("Positive");
		}
	}

}

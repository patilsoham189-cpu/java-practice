// Q: Check whether a given number is even or odd.
package coding;

import java.util.Scanner;

public class EvenOdd {
	
	public static void main(String[] args) {
		
		//Input
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number: ");
		int num = sc.nextInt();
		sc.close();
		
		//Output (checking even or odd)
		
		if(num % 2 == 0) {
			System.out.println("Output: "+num+" is even");
		}
		else {
			System.out.println("Output: "+num+" is odd");
		}
	}

}

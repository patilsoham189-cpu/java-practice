// Q: Print the first N terms of the Fibonacci series.
package coding;

import java.util.Scanner;

public class Fibonacci {
	
	public static void main(String[] args) {
		
		int num1 = 0;
		int num2 = 1;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int N = sc.nextInt();
		sc.close();
		if(N<1) {
			System.out.println("Invalid number...");
			return;
		}
		else if(N==1) {
			System.out.println(num1);
			return;
		}
		else if(N==2) {
			System.out.println(num1+" "+num2);
			return;
		}
		else {
			
			System.out.print(num1+" "+num2+" "); 
			
		for(int i=2; i<N; i++) {
			int next = num1+num2;
			System.out.print(next + " ");
			num1 = num2;
			num2 = next;
		}
	}
	}
}

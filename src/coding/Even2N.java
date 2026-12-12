// Q: Print all even numbers from 1 to N.
package coding;

import java.util.Scanner;

public class Even2N {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a positive number: ");
		int N = sc.nextInt();
		sc.close();
		if(N<1) {
			System.out.println("Invalid number...");
			return;
		}
		else if(N==1) {
			System.out.println("No even numbers...");
			return;
		}
		
		for(int i=2; i<=N; i++) {
			if(i%2==0) {
				System.out.println(i);
			}
		}
	}
	
}

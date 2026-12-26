// Q: Print an inverted right-angled star triangle pattern of N rows.
package pattern;

import java.util.Scanner;

public class InvertedTriangle {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int N = sc.nextInt();
		sc.close();
		
		if(N<1) {
			System.out.println("Invalid number...");
			return;
		}
		
		for(int i=N; i>0; i--) {
			for(int j=0; j<i; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
	}
}

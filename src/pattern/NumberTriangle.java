// Q: Print a right-angled number triangle pattern of N rows.
package pattern;

import java.util.Scanner;

public class NumberTriangle {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int N = sc.nextInt();
		sc.close();
		
		if(N<1) {
			System.out.println("Invalid number...");
			return;
		}
		
		for(int i=1; i<=N; i++) {
			for(int j=0; j<i; j++) {
				System.out.print(j+1);
			}
			System.out.println();
		}
		
	}
}

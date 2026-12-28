// Q: Print a centered pyramid star pattern of N rows.
package pattern;

import java.util.Scanner;

public class Pyramid {

	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter a number: ");
		int N = sc.nextInt();
		sc.close();
		
		if(N<1) {
			System.out.println("Invalid number...");
			return;
		}
		int size = N;
		for(int i=0; i<N; i++) {
			for(int j=0; j<size; j++) {
				if(i+j>=N-1) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
			size++;
		}
	}
	
}

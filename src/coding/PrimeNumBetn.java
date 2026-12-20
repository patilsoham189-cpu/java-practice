// Q: Print all prime numbers between a given start and end range.
package coding;

import java.util.Scanner;

public class PrimeNumBetn {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a  start number: ");
		int start = sc.nextInt();
		System.out.println("Enter a End number: ");
		int end = sc.nextInt();
		sc.close();
		
		if(start<1) {
			System.out.println("Invalid number...");
			return;
		}
		
		for(int i =start+1; i<end;i++) {
			
			int check = 1;
			
		for(int j=2; j*j<=i ; j++) {
			if(i%j==0) {
				check = 0;
				break;
			}

		}
		if(check == 1)
		System.out.print(i+" ");
		}
	}
}

// Q: Validate marks (0-100) and print PASS if >= 40, otherwise FAIL.
package coding;

import java.util.Scanner;

public class PassFail {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter marks: ");
		int marks = sc.nextInt();
		sc.close();
		
		if(marks<0 || marks>100) {
			System.out.println("Invalid marks...");
		}
		else if(marks>=40) {
			System.out.println("PASS");
		}
		else {
			System.out.println("FAIL");
		}
	}

}

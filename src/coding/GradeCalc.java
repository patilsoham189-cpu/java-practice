// Q: Calculate student grade based on marks (0-100).
package coding;

import java.util.Scanner;

public class GradeCalc {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter marks: ");
		int marks = sc.nextInt();
		sc.close();
		
		if(marks<0 || marks>100) {
			System.out.println("Invalid marks...");
		}
		
		else if(marks>=90) {
			System.out.println("A+");
		}
		
		else if(marks>=80) {
			System.out.println("A");
		}
		
		else if(marks>=70) {
			System.out.println("B");
		}
		
		else if(marks>=60) {
			System.out.println("C");
		}
		
		else if(marks>=50) {
			System.out.println("D");
		}
		
		else {
			System.out.println("F");
		}
		
	}
	
}

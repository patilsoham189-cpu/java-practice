// Q: Check whether a given number is an Armstrong number.
package coding;

import java.util.Scanner;

public class Armstrong {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		sc.close();
		
		if(num<1) {
			System.out.println("Invalid number...");
			return;
		}
		
		double check = 0;
		int temp = num;
		int count = 0;
		int temp1 = num;
		
		while(temp!=0) {
			count++;
			temp = temp / 10;
		}
		while(temp1!=0) {
			int ld = temp1 % 10;
			check = check + Math.pow(ld, count);
			temp1 = temp1 / 10;
		}
		
		if(check==num) {
			System.out.println("Armstrong number");
		}
		else {
			System.out.println("Not an armstrong number");
		}
	}

}

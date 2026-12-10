// Q: Print the multiplication table of a given positive number.
package coding;

import java.util.Scanner;

public class Table {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number: ");
		int num = sc.nextInt();
		sc.close();
		
		if(num<1) {
			System.out.println("Invalid number...");
			return;
		}
		
		for(int i=1; i<11;i++) {
			System.out.println(num+" * "+i+" = "+num*i);
		}
		
	}
	
}

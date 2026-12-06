// Q: Find the largest among three numbers.
package coding;

import java.util.Scanner;

public class Largest {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first number: ");
		int num1 = sc.nextInt();
		System.out.println("Enter second number: ");
		int num2 = sc.nextInt();
		System.out.println("Enter third number: ");
		int num3 = sc.nextInt();
		sc.close();
		
		if(num1==num2 && num2==num3) {
			System.out.println("All are equal");
		}
		else if(num1>=num2 && num1>=num3) {
			System.out.println("Largest: "+num1);
		}
		else if(num2>=num1 && num2>=num3) {
			System.out.println("Largest: "+num2);
		}
		else{
			System.out.println("Largest: "+num3);
		}
	}

}

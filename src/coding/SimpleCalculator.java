// Q: Take two numbers from the user and print addition, subtraction, multiplication, division, and remainder.
package coding;

import java.util.Scanner;

public class SimpleCalculator {
	
	public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	
	//Inputs from user
	
	System.out.println("Enter first number: ");
	double num1 = sc.nextDouble();
	System.out.println("Enter Second number: ");
	double num2 = sc.nextDouble();
	
	sc.close();
	
	//Print
	
	System.out.println("Addition: "+(num1+num2));
	System.out.println("Subtraction: "+(num1-num2));
	System.out.println("Multiplication: "+(num1*num2));
	if(num2==0.0) {
		System.out.println("Second number cannot be zero");
		return;
	}
	System.out.println("Division: "+(num1/num2));
	System.out.println("Remainder: "+(num1%num2));
	
	
	}
}

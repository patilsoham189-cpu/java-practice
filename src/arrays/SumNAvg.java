// Q: Calculate the sum and average of all elements in an array.
package arrays;

import java.util.Scanner;

public class SumNAvg {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("How many numbers?");
		int N = sc.nextInt();
		
		if(N<1) {
			System.out.println("Invalid number...");
			sc.close();
			return;
		}
		
		int[] arr = new int[N];
		
		System.out.println("Enter numbers one by one");
		for(int i=0;i<N;i++) {
			arr[i] = sc.nextInt();
		}
		sc.close();
		
		double sum = 0;
		
		for(int i=0;i<N;i++) {
			System.out.print(arr[i]+" ");
			sum = sum + arr[i];
		}
		System.out.println();
		
		System.out.println("Sum: "+sum);
		System.out.println("Average: "+sum/N);
		
	}

}

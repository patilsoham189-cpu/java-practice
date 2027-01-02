// Q: Find the second largest element in an array.
package arrays;

import java.util.Scanner;

public class SecondLarge{
	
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
		
		int largest = arr[0];
		int seclarge = Integer.MIN_VALUE;
		
		for(int i=0;i<N;i++) {
			System.out.print(arr[i]+" ");
			if(arr[i]>largest) {
			    seclarge = largest;
			    largest = arr[i];
			}
			if(arr[i]<largest && arr[i]>seclarge) {
				seclarge = arr[i];
			}
		}
		System.out.println();
		if(seclarge==Integer.MIN_VALUE) {
			System.out.println("Second largest number doesnt exist");
		}
		else {
			System.out.println("Second Largest: "+seclarge);
		}
		
	}
	
}
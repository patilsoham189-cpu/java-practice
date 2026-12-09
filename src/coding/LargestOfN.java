// Q: Find the largest number among N user-entered numbers.
package coding;

import java.util.Scanner;

public class LargestOfN {
	
	public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
	
	System.out.println("How many numbers: ");
	
//	int[] arr = new int[sc.nextInt()];
//	
//	System.out.println("Enter numbers: ");
//	
//	for(int i=0; i<arr.length;i++) {
//		arr[i]=sc.nextInt();
//	}
//	sc.close();
//	
//	for(int i=1; i<arr.length; i++) {
//		if(arr[i]>arr[0]) {
//			arr[0]=arr[i];
//		}
//	}
//	System.out.println("Largest: "+arr[0]);
	
	// BETTER APPROACH
	int n = sc.nextInt();
	System.out.println("Enter numbers: ");
	int max=Integer.MIN_VALUE;
	for(int i=0;i<n;i++) {
		int num = sc.nextInt();
		if(num>max) {
			max = num;
		}
	}
	System.out.println("Largest: "+max);
	
	sc.close();
	
	}

}

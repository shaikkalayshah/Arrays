package Arrays;

import java.util.Scanner;

public class Arrays7 {

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size :");
		int n = sc.nextInt();
		System.out.println("Enter the numbers : ");
		int[] num = new int[n];

		for (int i = 0; i < num.length;i++) {
			num[i] = sc.nextInt();
		}
		int smallest = num[0];
		for (int i = 1; i < n; i++) {
			if (num[i] < smallest) {
				smallest = num[i];
			}
		}
		System.out.println("Smallest number in the given array : " + smallest);
		sc.close();
	}

}

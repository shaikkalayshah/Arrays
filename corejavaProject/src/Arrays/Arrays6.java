package Arrays;

import java.util.Scanner;

public class Arrays6 {

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size :");
		int n = sc.nextInt();
		System.out.println("Enter the numbers : ");
		int[] num = new int[n];

		for (int i = 0; i < num.length;i++) {
			num[i] = sc.nextInt();
		}
		int largest = num[0];
		for (int i = 0; i < num.length; i++) {
			if (num[i] > largest) {
				largest = num[i];
			}
		}
		System.out.println("Largest number in the given array : " + largest);
		sc.close();
	}

}

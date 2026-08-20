package Arrays;

import java.util.Scanner;

public class Arrays2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size :");
		int n = sc.nextInt();
		System.out.println("Enter the numbers : ");
		int[] num = new int[n];

		int sum = 0;
		for (int i = 0; i < num.length; i++) {
			num[i] = sc.nextInt();
			sum = sum + num[i];
		}
		System.out.println("Sum of given numbers : " + sum);
		sc.close();
	}

}

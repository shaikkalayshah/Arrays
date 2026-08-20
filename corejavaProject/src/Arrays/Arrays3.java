package Arrays;

import java.util.Scanner;

public class Arrays3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size :");
		int n = sc.nextInt();
		System.out.println("Enter the numbers : ");
		int[] num = new int[n];

		int sub = 0;
		for (int i = 0; i < num.length; i++) {
			num[i] = sc.nextInt();
			sub = sub - num[i];
		}
		System.out.println("Sum of given numbers : " + sub);
		sc.close();
	}

}

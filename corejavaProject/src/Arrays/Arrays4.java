package Arrays;

import java.util.Scanner;

public class Arrays4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size :");
		double n = sc.nextInt();
		System.out.println("Enter the numbers : ");
		double[] num = new double[(int) n];

		double mul = 0;
		for (int i = 0; i < num.length; i++) {
			num[i] = sc.nextInt();
			mul = mul + num[i];
		}
		System.out.println("Sum of given numbers : " + mul);
		sc.close();
	}

}

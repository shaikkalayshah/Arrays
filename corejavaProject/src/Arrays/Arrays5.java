package Arrays;

import java.util.Scanner;

public class Arrays5 {

	void avg(int[] num) {
		double sum = 0;
		int n = num.length;
		for (int i = 0; i < num.length; i++) {

			sum = sum + num[i];
		}
		double avg = (sum) / n;
		System.out.println("The avg of given number is : " + avg);
	}

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size :");
		int n = sc.nextInt();
		System.out.println("Enter the numbers : ");
		int[] num = new int[n];
		for (int i = 0; i < num.length; i++) {
			num[i] = sc.nextInt();
		}

		avg(num);
		sc.close();
	}

}

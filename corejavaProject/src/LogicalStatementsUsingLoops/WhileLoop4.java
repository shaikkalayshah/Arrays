package LogicalStatementsUsingLoops;

import java.util.Scanner;

public class WhileLoop4 {

	void happyNumber(int num) {
		int rem = 0;
		while (num > 9 & num != 4) {
			int sum = 0;

			while (num > 0) {
				rem = num % 10;
				int num1 = rem * rem;
				sum += num1;
				num = num / 10;
			}
			num = sum;
		}
		if (num == 1) {
			System.out.println("Happy Number!!!");
		} else {
			System.out.println("Not Happy Number!!!");
		}
	}

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = sc.nextInt();

		happyNumber(num);
		sc.close();

	}

}

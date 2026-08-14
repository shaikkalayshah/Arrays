package LogicalStatementsUsingLoops;

import java.util.Scanner;

public class WhileLoop3 {

	void magicNumber(int num) {
		int rem = 0;
		int orginal = num;

		while (num > 9) {
			int sum = 0;

			while (num > 0) {
				rem = num % 10;
				sum = +rem;
				num = num / 10;
			}
			num = sum;
		}
		if (num == 1) {
			System.out.println("Magic Number!!!");
		} else {
			System.out.println("Not Magic Number!!!");
		}
	}

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = sc.nextInt();

		magicNumber(num);
		sc.close();

	}

}

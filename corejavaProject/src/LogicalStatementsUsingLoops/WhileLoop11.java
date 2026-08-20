package LogicalStatementsUsingLoops;

import java.util.Scanner;

public class WhileLoop11 {

	void automorphicNumber(int n) {
		int count = 0;
		int square = 0;
		int temp = 0;

		while (temp > 0) {
			count++;
			temp = temp / 10;
		}
		int divisor = 1;
		for (int i = 0; i <= count; i++) {
			divisor = divisor * 10;
		}
		if (square % divisor == n) {
			System.out.println("Automorphic number");
		} else {
			System.out.println("Not an Automorphic number");

		}
	}

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number :");
		int n = sc.nextInt();

		automorphicNumber(n);
		sc.close();
	}

}

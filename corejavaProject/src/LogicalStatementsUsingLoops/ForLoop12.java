package LogicalStatementsUsingLoops;

import java.util.Scanner;

public class ForLoop12 {

	void primeNumber(int n) {
		for (int i = 2; i <= n; i++) {
			if (n % i == 0) {
				System.out.println("" + n);
			}
		}
	}

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(" ");
		int n = sc.nextInt();

		primeNumber(n);

	}

}

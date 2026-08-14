package LogicalStatementsUsingLoops;

import java.util.Scanner;

public class WhileLoop1 {

	void largestDigit(int n) {
		int r = 0;
		int largest = 0;
		while (n > 0) {
			r = n % 10;
			if (r > largest) {
				largest = r;
			}
			n = n / 10;
		}
		System.out.println("Largest digit in the give number is : " + largest);
	}

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number :");
		int n = sc.nextInt();

		largestDigit(n);
		sc.close();
	}

}

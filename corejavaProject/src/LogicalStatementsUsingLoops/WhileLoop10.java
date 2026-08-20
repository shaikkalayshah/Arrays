package LogicalStatementsUsingLoops;

import java.util.Scanner;

public class WhileLoop10 {

	void secondLargestDigit(int n) {
		int largest = -1;
		int secondLargest = -1;
		while (n > 0) {
			int digit = n % 10;
			if (digit > largest) {
				secondLargest = largest;
				largest = digit;
			} else if (digit > secondLargest && digit != largest) {
				secondLargest = digit;
			}
			n = n / 10;
		}
		if (secondLargest == -1) {
			System.out.println("Second Largest digit is dont exists in the give number !!!");
		} else {
			System.out.println("Second Largest digit = " + secondLargest);
		}
	}
	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number :");
		int n = sc.nextInt();

		secondLargestDigit(n);
		sc.close();
	}

}

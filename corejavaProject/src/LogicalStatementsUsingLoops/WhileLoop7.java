package LogicalStatementsUsingLoops;

import java.util.Scanner;

public class WhileLoop7 {

	void palindromeNumber(int num) {
		int original = num;
		int rev = 0;
		while (num > 0) {
			int digit = num % 10;
			rev = rev * 10 + digit;
			num = num / 10;
		}
		if (original == rev) {
			System.out.println("The give Number is Palindrome");
		} else {
			System.out.println("The give Number is Not Palindrome");
		}
	}

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = sc.nextInt();

		palindromeNumber(num);
	}

}

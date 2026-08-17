package LogicalStatementsUsingLoops;

import java.util.Scanner;

public class WhileLoop8 {

	void positiveNumber() {
		int num;
		do {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter a number : ");
			num = sc.nextInt();
		} while (num <= 0);
		System.out.println("Positive number is entered");
	}

	void main(String[] args) {

		positiveNumber();

	}

}

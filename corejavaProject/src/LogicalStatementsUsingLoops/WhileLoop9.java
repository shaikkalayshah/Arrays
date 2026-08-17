package LogicalStatementsUsingLoops;

import java.util.Scanner;

public class WhileLoop9 {

	void simpleCalculator() {
		Scanner sc = new Scanner(System.in);
		int choice;
		int a, b;
		do {
			System.out.println("\n-------MENU---------");
			System.out.println("1.Addition");
			System.out.println("2.Subtraction");
			System.out.println("3.Multiplcation");
			System.out.println("4.Division");
			System.out.println("5.Exit");

			System.out.println("Enter a choice : ");
			choice = sc.nextInt();
			if (choice >= 1 && choice <= 4) {
				System.out.println("Enter First number :");
				a = sc.nextInt();

				System.out.println("Enter Second Number :");
				b = sc.nextInt();

				switch (choice) {
				case 1:
					System.out.println("Result = " + (a + b));
					break;
				case 2:
					System.out.println("Result = " + (a - b));
					break;
				case 3:
					System.out.println("Result = " + (a * b));
					break;
				case 4:
					System.out.println("Result = " + (a / b));
					break;
				}
			} else if (choice != 5) {
				System.out.println("Invalid choice");
			}
		} while (choice != 5);
		System.out.println("Calculator closed.");
	}

	void main(String[] args) {
		simpleCalculator();

	}

}

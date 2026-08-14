package LogicalStatementsUsingLoops;

import java.util.Scanner;

public class WhileLoop2 {

	void smallestDigit(int num) {
		int smallest = 9;
		while (num > 0) {
			int rem = 0;
			rem = num % 10;
			if (rem < smallest) {
				smallest = rem;
			}
			num = num / 10;
		}
		System.out.println("Smallest digit in the give number is : " + smallest);

	}

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = sc.nextInt();

		smallestDigit(num);
		sc.close();
	}

}

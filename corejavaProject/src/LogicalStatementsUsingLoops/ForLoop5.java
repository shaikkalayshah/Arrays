package LogicalStatementsUsingLoops;

import java.util.Scanner;

public class ForLoop5 {

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Main method started");
		System.out.println("Enter a number : ");
		int num = sc.nextInt();
		int count = 0;
		while (num > 0) {
			int rem = num % 10;
			count = count+rem;
			num = num / 10;
		}
		System.out.println("Sum of digit for number: " + count);
		sc.close();
	}

}

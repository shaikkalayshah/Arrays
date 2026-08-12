package LogicalStatementsUsingLoops;

import java.util.Scanner;

public class ForLoop9 {

	void factorialNum(int num) {
		int fact = 1;
		for (int i = 1; i <= num; i++) {
			fact = fact * i;
		}
		System.out.println("Factorial : " + fact);
	}

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Main method started");
		System.out.println("Enter a number : ");
		int num = sc.nextInt();

		factorialNum(num);
		System.out.println("Main method ended");
		sc.close();
	}

}

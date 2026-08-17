package LogicalStatementsUsingLoops;

import java.util.Scanner;

public class WhileLoop5 {

	void countDigit(int num) {
		int c = 0;
		while (num > 0) {
			num = num / 10;
			c++;
		}
		System.out.println("Number of digit : " + c);
	}

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = sc.nextInt();

		countDigit(num);
	}

}

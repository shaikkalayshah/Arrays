package LogicalStatementsUsingLoops;

import java.util.Scanner;

public class ForLoop11 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a marks of 10 student : ");
		int n = sc.nextInt();
		int above = 0;
		int below = 0;
		int highest = 0;

		for (int i = 1; i <= 10; i++) {
			System.out.println("Student" + i + ":");
			int marks = sc.nextInt();
			if (marks >= 40) {
				above++;
			} else {
				below++;
			}
			if (marks > highest) {
				highest = marks;
			}
		}
		System.out.println("\n Student scored above 40:" + above);
		System.out.println(" Student scored below 40:" + below);
		System.out.println("\n Highest marks :" + highest);

	}

}

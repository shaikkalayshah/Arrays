package LogicalStatementsUsingLoops;

import java.util.Random;
import java.util.Scanner;

public class ForLoop10 {

	public static void main(String[] args) {
		Random r = new Random();
		Scanner sc = new Scanner(System.in);
		int x = r.nextInt(10);
		for (int i = 1; i <= 3; i++) {
			System.out.println("Enter a number between 0-9: ");
			int n = sc.nextInt();

			if (n == x) {
				System.out.println("You have Won!!");
				break;
			} else {
				System.out.println("Worng guess!!");

			}
		}

		System.out.println("You Lost Better Luck next time !!");
		System.out.println("Random number was : " + x);
		sc.close();

	}

}

package LogicalStatements;

import java.util.Scanner;

public class LogSt8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Age:");
		int age = sc.nextInt();
		
		if (age >= 18) {
			
			System.out.println("Eligible");
		}
		else {
			System.out.println(" Not Eligible");
		}
		sc.close();
	}

}

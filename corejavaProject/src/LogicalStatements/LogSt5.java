package LogicalStatements;

import java.util.Scanner;

public class LogSt5 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Character:");
		char ch = sc.next().charAt(0);
		
		if (ch == '!' || ch == '@' || ch == '#' || ch == '$' || ch == '%' ||
	            ch == '^' || ch == '&' || ch == '*') {
			
			System.out.println(ch +" is a special character");
		}
		else {
			System.out.println(ch+ " is a not a special character");
		}
	}

}

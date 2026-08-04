package LogicalStatements;

import java.util.Scanner;

public class LogSt7 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Character:");
		char ch = sc.next().charAt(0);
		
		if (ch >= 'A' && ch <= 'Z') {
			
			System.out.println(ch +"Uppercase letter");
		}
		else if(ch >= 'a' && ch <= 'z') {
			System.out.println(ch+ " Lowercase letter");
		}else {
			System.out.println("invalid input !! please enter only alphabet.");
		}
		sc.close();
	}

}

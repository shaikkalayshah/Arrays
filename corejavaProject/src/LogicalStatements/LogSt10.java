package LogicalStatements;

import java.util.Scanner;

public class LogSt10 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Marks:");
		int mark = sc.nextInt();
		
		if(mark>=90 && mark<=100) {
			System.out.println("A");
		}
		else if(mark>=75 && mark<=89) {
			System.out.println("B");
		}
		else if(mark>=60 && mark<=74) {
			System.out.println("C");
		}
		else if(mark>=60 && mark<=74) {
			System.out.println("C");
		}
		else if(mark>=35 && mark<=59) {
			System.out.println("D");
		}
		else {
			System.out.println("Fail");
		}
		sc.close();
	}

}

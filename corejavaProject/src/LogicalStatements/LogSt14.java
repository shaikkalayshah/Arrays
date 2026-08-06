package LogicalStatements;

import java.util.Scanner;

public class LogSt14 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter player age : ");
		int age = sc.nextInt();
		if(age<=30) {
			System.out.println("Have you passed your fitness (yes/no)?");
			String fitness = sc.next();
			if(fitness .equalsIgnoreCase("yes")) {
				System.out.println("Enter your batting avg");
				int batAvg = sc.nextInt();
				if(batAvg>40) {
					System.out.println("your selected are for the team");
				}else {
					System.out.println("-------------------------------------------------");
					System.out.println("Sorry your batting avg is low");
				}
			}else {
				System.out.println("-------------------------------------------------");
				System.out.println("Sorry you need to clear fitness test");
			}
		}else {
			System.out.println("-------------------------------------------------");
			System.out.println("Sorry you age dont match our requirement");

		}
		
	}

}

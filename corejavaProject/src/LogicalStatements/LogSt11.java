package LogicalStatements;

import java.rmi.server.SocketSecurityException;
import java.util.Scanner;

public class LogSt11 {
	

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int correctPin = 1234;
		double balance = 10000;
		System.out.println("Enter a Pin :");
		int pin = sc.nextInt();
		
		if(correctPin==pin) {
			System.out.println("Enter a withdrawal amount :");
			double amount = sc.nextDouble();	
		if(amount<=balance) {
			balance = balance -amount;
			System.out.println("---------------------------------------");
			System.out.println("Withdrawal Successful");
			System.out.println("Remaining balance"+balance);
		}else {
			System.out.println("insufficent balance");
		}
			}else {
			System.out.println("Invalid Pin");
		}
		}
}
		
	

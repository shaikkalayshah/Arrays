package LogicalStatementsUsingLoops;

import java.util.Scanner;

public class ForLoop1 {
	
	static void multiplcationTable(int n){
		for(int i=1;i<=10;i++) {
			System.out.println(n+"x"+i+"="+(n*i));
			
		}
	}
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Main method started");
		System.out.println("Enter a number : ");
		int n = sc.nextInt();

		multiplcationTable(n);
		System.out.println("Main method ended");
		sc.close();

	}
}

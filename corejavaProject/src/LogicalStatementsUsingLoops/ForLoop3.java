package LogicalStatementsUsingLoops;

import java.util.Scanner;

public class ForLoop3 {
	
	static void findFactor(int n) {
		for(int i=1; i<= n/2;i++) {
			if(n%i==0) {
				System.out.print(i+" ");
			}
		}
		System.out.print(n);

	}

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Main method started");
		System.out.println("Enter a number : ");
		int n = sc.nextInt();

		findFactor(n);
		System.out.println();
		System.out.println("Main method ended");
		sc.close();
	}

	 
	}



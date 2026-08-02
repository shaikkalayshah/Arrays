package Operators;

import java.util.Scanner;

public class UnaryOp1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first number :");
		int a = sc.nextInt();
		System.out.println(++a);
		
		System.out.println("Enter second number :");
		int b = sc.nextInt();
		System.out.println(b++);
		
		sc.close();
	}

}

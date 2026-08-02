package Operators;

import java.util.Scanner;

public class UnaryOp3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("enter first number:");// to get +ve number to -ve
		int a = sc.nextInt();
		System.out.println(-a);
		
		System.out.println("enter second number:");
		int b = sc.nextInt();
		System.out.println(-b);//to get -ve number to +ve 

	}

}

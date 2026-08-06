package LogicalStatements;

import java.util.Scanner;

public class LogSt12 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String username = "shaikkalayshah";
		String password = "shaik@1234";

		System.out.println("Enter a username :");
		String un = sc.nextLine();
		
		if(username.equals(un)) {
			System.out.println("Enter password :");
			String pass = sc.nextLine();
			
			if(password.equals(pass)) {
				System.out.println("Login successful!!!");
			}else {
				System.out.println("Invalid password");
			}
		}else {
				System.out.println("Invalid username");}
			}
				
			}


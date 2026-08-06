package LogicalStatements;

import java.util.Scanner;

public class LogSt13 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the purchase amount");
		double pa = sc.nextDouble();
		if(pa>=1000) {
			System.out.println("Are you premium member (yes/no)?");
			String pm = sc.next();
			if( pm .equalsIgnoreCase("yes")) {
				System.out.println("Your are eligible ");
				double discount = pa/100*20;
				double finalAmount = pa-discount;
				System.out.println("Your final price after premium member discount : "+finalAmount);
			}else {
				System.out.println("your are not eligible ");
				double discount = pa/100*10;
				double finalAmount = pa-discount;
				System.out.println("Your final price after discount : "+finalAmount);
			}
		}else {
			System.out.println("Sorry your not eligible for discount");
		}
	}

}

package Arrays;

import java.util.Scanner;

public class Arrays18 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[][] a = new int[3][3];
		System.out.println("Enter 3 x 3 matrix : ");

		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length; j++) {
				a[i][j] = sc.nextInt();
			}
		}
		System.out.println("Original matrix:");
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length; j++) {
				System.out.print(a[i][j] + " ");
			}
			System.out.println(" ");
		}
		System.out.println("Modified matrix:");
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length; j++) {
				if (a[i][j] % 2 == 0) {
					a[i][j] = 0;
				} else {
					a[i][j] = -1;
				}
				System.out.print(a[i][j] + " ");
			}
			System.out.println(" ");
		}
	}

}

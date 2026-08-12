package LogicalStatementsUsingLoops;

public class ForLoop4 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		System.out.println("Perfect number between the range 1 to 100");

		for (int num = 1; num <= 100; num++) {
			int sum = 0;
			for (int i = 1; i < num/2; i++) {
				if (num % i == 0) {
					sum = sum + i;
				}
			}
			if (sum == num) {
				System.out.println(num);
			}
		}

	}

}

package LogicalStatementsUsingLoops;

public class ForLoop7 {

	public static void main(String[] args) {
		int sum = 0;
		for (int i = 1; i <= 100; i++) {
			if (i % 2 != 0) {
				sum = sum + i;
			}
		}
		System.out.println("Sum of the odd number for range between 1 to 100  : " + sum);
	}

}

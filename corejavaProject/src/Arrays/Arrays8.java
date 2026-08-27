package Arrays;

public class Arrays8 {

	public static void main(String[] args) {
		int[][] a = { { 1, 1, 0 }, { 1, 1, 1 }, { 0, 1, 1 } };
		int[] row = new int[a.length];
		int[] col = new int[a.length];
		System.out.println("Original matrix:");
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length; j++) {
				System.out.print(a[i][j] + " ");
			}
			System.out.println(" ");
		}
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length; j++) {
				if (a[i][j] == 0) {
					row[i] = 1;
					col[i] = 1;
				}
			}
		}
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length; j++) {
				if (row[i] == 1 || col[j] == 1) {
					a[i][j] = 0;
				}
			}
		}
		System.out.println("Modified matrix:");
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length; j++) {
				System.out.print(a[i][j] + " ");
			}
			System.out.println(" ");
		}

	}
}

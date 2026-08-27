package Arrays;

public class Arrays16 {

	public static void main(String[] args) {

		int[][] a = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

		for (int i = 0; i < a.length; i += 2) {
			int temp = a[i][0];
			a[i][0] = a[i][2];
			a[i][2] = temp;
		}
		for (int j = 0; j < a[1].length; j++) {
			if (j != 1) {
				a[1][j] = a[1][j] * 2;
			}
		}
		for (int i = 0; i < a.length; i++) {
			a[i][i] = a[i][i] * a[i][i];
		}
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				System.out.print(a[i][j] + "\t");
			}
			System.out.println();
		}

	}

}

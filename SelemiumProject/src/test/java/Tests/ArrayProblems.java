package Tests;

public class ArrayProblems {

	public static void main(String[] args) {

		// FIND SMALLEST NUMBER FROM MATRIX and then on that row/column find max

		int e[][] = { { 54, 44, 53 }, { 43, 0, 85 }, { 41, 23, 60 } };
		int min = e[0][0];
		int mincolumnno = 0;
		for (int i = 0; i < e.length; i++) {
			for (int j = 0; j < e[i].length; j++) {
				if (e[i][j] < min) {
					min = e[i][j];
					mincolumnno = j;
					}
			}

		}
		System.out.println(min);
		int max = e[0][mincolumnno];
		for (int i = 0; i < 3; i++) {
			if (e[i][mincolumnno] > max) {
				max = e[i][mincolumnno];
			}
		}
		System.out.println(max);
	}

}

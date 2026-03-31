package Tests;

public class Arrays {
//1-D ARRAY
	public static void main(String[] args) {
		int b[] = { 3, 4, 5, 6, 7, 9 };
		for (int i = 0; i < b.length; i++) {
			System.out.println(b[i]);
		}

//2-D ARRAY
		int c[][] = new int[2][3]; // [rows][column]
		c[0][0] = 22;
		c[0][1] = 28;
		c[0][2] = 24;
		c[1][0] = 23;
		c[1][1] = 25;
		c[1][2] = 24;

//ITERATING THROUGH LOOP-2D
		for (int i = 0; i < c.length; i++) {
			for (int j = 0; j < c[i].length; j++) {
				System.out.print(c[i][j] + " ");
			}
			System.out.println();
		}

		int d[][] = { { 3, 4, 5 }, { 4, 6, 8 }, { 4, 2, 6 } };
		for (int i = 0; i < d.length; i++) {
			for (int j = 0; j < d[i].length; j++) {
				System.out.print(d[i][j] + " ");
			}
			System.out.println();
		}

// FIND SMALLEST NUMBER FROM MATRIX

		int E[][] = { { 54, 44, 53 }, { 43, 64, 85 }, { 41, 23, 60 } };
		int min = E[0][0];
		for (int i = 0; i < E.length; i++) {
			for (int j = 0; j < E[i].length; j++) {
				if (E[i][j] < min) {
					min = E[i][j];

				}
			}

		}

		System.out.println(min);

	}

}

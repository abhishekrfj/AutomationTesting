package Tests;

import java.util.ArrayList;

public class CollectionDemo {
	// print unique numbers from the list
	public static void main(String[] args) {

		int a[] = { 2, 3, 5, 4, 3, 6, 8, 9, 5, 4, 3, 5, 8, 9, 5, 4, 3 };
		ArrayList<Integer> ab = new ArrayList<Integer>();
		for (int i = 0; i < a.length; i++) {
			int k = 0;
			if (!ab.contains(a[i])) {
				ab.add(a[i]);
				k++;
				for (int j = i + 1; j < a.length; j++) {
					if (a[i] == a[j]) {
						k++;
					}

				}
				System.out.println("The repetation of " + a[i] + " is " + k + " times");
				if (k == 1) {
					System.out.println("The Unique Number is " + a[i]);
				}

			}

		}

	}

}

package Tests;

public class FirstTest {
	public static void main(String[] args) {
		int a = 5;
		int b = 7;
		int c = a + b;
		String value = "abhi gupta";

		System.out.println(a + b);
		System.out.println("Hello Abhishek kumar, How are you ");
		System.out.println("The sum of two numbers is: " + a + b);
		System.out.println("The sum of two numbers is: " + (a + b));
		System.out.println("The sum of numbers is: " + c);
		System.out.println("Employee Name  is: " + value);
//FOR LOOP
		for (int i = 1; i < 6; i = i + 2) {
			if (i > 0) {
				System.out.println(i);
			}
//WHILE LOOP
			int d = 0;
			while (d < 10) {
				System.out.println(d);
				d++;
			}
//DO WHILE LOOP
			int j = 20;
			do {
				System.out.println(j);
				j++;
			} while (j < 30); // 1 loop of execution is guarantee always but in while loop not

		}

	}
}

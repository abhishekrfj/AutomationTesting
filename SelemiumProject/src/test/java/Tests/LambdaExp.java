package Tests;

import java.util.ArrayList;

import org.testng.annotations.Test;

public class LambdaExp {
    @Test
	public void regular() {
		ArrayList<String> names = new ArrayList<String>();
		names.add("Abhsiehk");
		names.add("Aak");
		names.add("raj");
		names.add("Aamji");
		names.add("pankaj");
		int count = 0;

		for (int i = 0; i < names.size(); i++) {
			String actual = names.get(i); // to pull the element from arraylist
			if (actual.startsWith("A")) {
				count++;
			}
		}
		System.out.println(count);
	}

}

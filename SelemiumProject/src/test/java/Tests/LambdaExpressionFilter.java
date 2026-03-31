package Tests;
import java.util.*;
import java.util.stream.Stream;
import org.testng.annotations.Test;

public class LambdaExpressionFilter {
@Test
	public void StreamMap() {
		ArrayList<String> names = new ArrayList<String>();
		names.add("manish");
		names.add("Abhi");
		names.add("kanha");
		names.add("subham");
		names.add("man");
		names.add("Don");
		names.add("women");

		// print names which have last letter as "a" with upper case
		Stream.of("Abhijeet","Don","Alekhya","Adam","Rama").filter(s->s.endsWith("a")).map(s->s.toUpperCase())
				.forEach(s->System.out.println(s));
		
		

	}

}

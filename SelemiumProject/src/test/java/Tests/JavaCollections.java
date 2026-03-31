package Tests;

import java.util.ArrayList;

//java collection:-List(ArrayList,LinkedList,Vector) |Set(HashSet,LinkedHashset,TreeSet)
//Map(HashMap,TreeMap,LinkedHashMap)

public class JavaCollections {
  //ArrayList-can accept duplicate values also
	//Array has fixed size while arrayList can grow dynamically
	public static void main(String[] args) {
		//it is very flexible to work in arrayList
		ArrayList<Integer> al=new ArrayList<Integer>();
		al.add(4);
		al.add(3);
		al.add(0, 9); //putting value at some index
		al.remove(0);//remove value from that index
		
		System.out.println(al.isEmpty());
		System.out.println(al.indexOf(3));
		System.out.println(al);
		System.out.println(al.get(1));
		System.out.println(al.contains(4));

		

		
		
		
		
		
		
		
		
		
		
		

	}

}

package Tests;

import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashTable {
 
	public static void main(String[] args) {
		Hashtable<Integer, String> hs = new Hashtable<Integer, String>();
		hs.put(0, "hello");
		hs.put(1, "good");
		hs.put(2, "ok");
		hs.put(3, "evening");
		System.out.println(hs.get(3));
		hs.remove(1);
		// converting hashmap into set
		Set sn = hs.entrySet();
		Iterator it = sn.iterator();
		while (it.hasNext()) {
			// printing seperate key value pair using this
			Map.Entry mp = (Map.Entry) it.next();
			System.out.println(mp.getKey());
			System.out.println(mp.getValue());

		}

	}

}

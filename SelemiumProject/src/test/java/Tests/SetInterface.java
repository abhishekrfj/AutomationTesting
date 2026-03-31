package Tests;

import java.util.HashSet;
import java.util.Iterator;

public class SetInterface {
    //does not accept duplicate values
	//unordered collection of data
	//Hashset,treeset,linkedhashset implements set interface
	public static void main(String[] args) {
         HashSet<String> hs=new HashSet<String>();
         hs.add("USA");
         hs.add("UK");
         hs.add("INDIA");
         hs.add("INDIA");
         hs.add("GAYA");
         hs.add("RFJ");
         hs.add("PAT");
         System.out.println(hs);
         System.out.println(hs.size());
         System.out.println(hs.isEmpty());
         
        //iterator 
         //everytime it will go to next pointer,initially it is on the base of the set
         Iterator <String>it=hs.iterator(); //creating object of iterator 
         System.out.println(it.next());
         System.out.println(it.next());
 //also we can iterate through while loop,"Hasnext" checks that the next index is present or not
         //pull out the value in non sequence order
         while(it.hasNext()) {
        	 System.out.println(it.next());
         }

         
         
         
         
         

         
         
		
		
		
		
		
		
		
	}

}

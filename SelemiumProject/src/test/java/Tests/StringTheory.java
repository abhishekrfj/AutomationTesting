package Tests;

public class StringTheory {

	public static void main(String[] args) {
      String a="Hello world";
      String b="Hello world";
      a.concat("abhishek"); //strings are immutable cant modify or change the original content
      //so we have to store it in another memory
      String c=a.concat("abhishek");
      String s1=new String("hello");
      String s2=new String("hello");
 //if strings are immutable so how to work with original strings-so for this we have String
 //string-buffers and string-builders as these are mutable
      StringBuffer sb=new StringBuffer("hello");
      sb.append("world");//can modify original content now
      sb.insert(2, "she");
      sb.replace(5, 7, "mk");
      sb.deleteCharAt(12);
      sb.reverse();
      System.out.println(sb);
  //String Builder is not thread safe .it is non synchronized,it is faster--VVI
      
//diffrences beetween equals and "=="
      //== check references of both variable is same or not
      // equals check contents are same or not
      
      
      
      
      
      
      
      
      
      
      
      
      
      
           
	}

}

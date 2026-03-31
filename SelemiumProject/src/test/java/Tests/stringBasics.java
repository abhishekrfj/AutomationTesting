package Tests;

public class stringBasics {

	public static void main(String[] args) {
    
		String a="javatraining";
		System.out.println(a.charAt(0));
		System.out.println(a.indexOf("v"));
		System.out.println(a.substring(3,5));
		System.out.println(a.substring(0));
		System.out.println(a.concat("Abhishek"));
		System.out.println(a.trim()); //trim all white spaces
		a.toUpperCase();
		a.toLowerCase();
		//split on the basis of delimeter
		String arr[]=a.split("t"); //returns string array
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		
		System.out.println(a.replace("t", "m"));
		
		 
		 
		
	}

}

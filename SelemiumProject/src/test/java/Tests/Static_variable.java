package Tests;

public class Static_variable {
    //static concept *belong to class only so class variable 
	// instance variables-change for object to object
	String name;
	String address;
	static String city="patna";
	//how can we say that object shares the same variable so for this:-
	static int i=0;//this is shared by all objects thats why it will get incremented for each obj
  //when we remove static -sharing ended for the objects
	Static_variable(String name, String address) {
		// assign these local variables to instance variable so that scope of these
		// become classLevel by this keyword
		// this refer to current class instance
		this.name = name;
		this.address = address;
		i++;
		System.out.println(i);
	}

	public void getAddress() {
		System.out.println(address+"  "+city);
		
	}
	//static method only allows static variables
	//for calling static method we need not to depend upon objects creation,call it by className
	public static void getcity() {
		System.out.println("my static method city is :-"+city);
		
	}
	//static block used to initialize all static variables here separately
	static {
		int j=0;
		String roll="3";
	}
	

	public static void main(String[] args) {
		// if address is same for all objects and this thing i know then to save memory
		// we make it static so that all objects will refer that same variable
		Static_variable obj1 = new Static_variable("abhi", "Bus stand");
		Static_variable obj2 = new Static_variable("abhishek", "Hero agency");
		obj1.getAddress();
		obj2.getAddress();
		Static_variable.getcity();//by class name we are calling static methods
		//assigning value to variables
		Static_variable.i=4;
		obj1.address="gujarat";

	}
}

package Tests;

public class StaticVariable {
	//instance variables-change for object to object
	String name;
	String address;
    String city;
	
    StaticVariable(String name,String address,String city) {
    //assign these local variable to instance variable so that scope of these become classLevel
    //this refer to current class instance
    	this.name=name;
    	this.address=address;
    	this.city=city;
	}
    public void getAddress() {
    	System.out.println(address);
    }

	public static void main(String[] args) {
		//if address is same for all objects and this thing i know then to save memory
		//we make it static so that all objects will refer that variable
		StaticVariable obj1=new StaticVariable("abhi","Bus stand","patna");
		StaticVariable obj2=new StaticVariable("abhishek","Hero agency","patna");
		obj1.getAddress();
		obj2.getAddress();


	}

}

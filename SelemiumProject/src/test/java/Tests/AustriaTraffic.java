package Tests;

//for defining methods of interface -use implement keyword
//one class can also implement more than one interface by comma and then complete its methods
//also like-public class AustriaTraffic implements centralTraffic, abc etc.
public class AustriaTraffic implements centralTraffic {

	public static void main(String[] args) {
//through this instance creation we can only access interface methods and variables
		centralTraffic ct = new AustriaTraffic();
		ct.redgo();
		ct.greengo();
		ct.yellowgo();
//for accessing our own methods in this class we have to create instance of this class only
		AustriaTraffic at = new AustriaTraffic();
		at.WalkIn();
	}

	@Override
	public void greengo() {
		System.out.println("greengo implementation");
	}

	@Override
	public void yellowgo() {
		System.out.println("yellowgo implementation");
	}

	@Override
	public void redgo() {
		System.out.println("redgo implementation");
	}

	public void WalkIn() {
		System.out.println("Walk in");
	}

}

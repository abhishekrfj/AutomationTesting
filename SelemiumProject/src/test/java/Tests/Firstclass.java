package Tests;

public class Firstclass {
	int a=5;
	public void getData() {
		System.out.println("I am in class method");
	}

	public static void main(String[] args) {
	    Firstclass fc=new Firstclass();
	    fc.getData();
	    System.out.println(fc.a);
	    Secondclass sc=new Secondclass();
	    sc.setData();

	}

}

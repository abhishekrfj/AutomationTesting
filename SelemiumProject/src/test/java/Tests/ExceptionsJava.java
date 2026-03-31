package Tests;

//try catch mechanism
//one try can be followed by multiple catch blocks
//catch should be an immediate block after try
//finally block always executed unless we forcefully stopping JVM to run
public class ExceptionsJava {

	public static void main(String[] args) {

		int a = 4;
		int b = 3;
		int c = 0;
		try {
			int arr[]= {2,4,4,5,6};
			//int k = b / c;
			System.out.println(arr[8]);
			//System.out.println(k);
			// it is general exception belongs to parent,we have specific exceptions also
		} catch (ArithmeticException et) {
			System.out.println("I catched teh arithmetic exception");
		}

		catch (IndexOutOfBoundsException ibe) {
			System.out.println("I catched indexOutOfBoundsException");
		}
		
		catch (Exception e) {
			System.out.println("I catched the exception");
		}
		
		finally{
	//used generally when our test pass or fail we have to delete unwanted data or cookies
    //that thing we will write in finally block in automation testing
			System.out.println("deleted cookies ");
		}

	}

}

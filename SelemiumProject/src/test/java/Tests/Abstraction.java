package Tests;
//Abstract classes and methods---------
/*- Parent Class: Defines Aircraft Body Construction rules.
- Child Classes: Different aircraft companies inherit the parent class and use those methods to build their own aircraft.
- Unique Method: The Aircraft color method is unique to each company (depends on their logo).
- In the parent class, this method is defined without a body → called an Abstract Method.

Key Points-----------
- If a class has any abstract method, the class itself becomes an Abstract Class.
- Unlike Interfaces, an abstract class can also have concrete methods (methods with implementation).
- Abstract classes achieve partial abstraction (not full abstraction like interfaces).
*/
public class Abstraction {
	//process of hiding the implementation details from the user,only the functionality will
	//be provided to the user means the user will have the information on what the object does 
	//instead of how it does it
	public static void main(String[] args) {
    // classes which is declared with the abstract keyword is known as abstract class in java
	//it can have abstract method(without the body) and non-abstract method(with body)
	//abstract classes achieves partial abstraction 
	//interfaces on the other hand are used for 100% abstraction
	}

}

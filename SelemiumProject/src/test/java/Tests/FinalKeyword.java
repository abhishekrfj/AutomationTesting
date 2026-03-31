package Tests;
//What is Package?

//A package in Java is simply a way to group related classes and interfaces together, like putting files into a folder.
//A package is a namespace that organizes classes and interfaces, helping avoid name conflicts and making code easier to manage.

//Here, myPackage is the package name. You can import and use it in other programs with:
//import myPackage.MyClass;

public class FinalKeyword {
//we can also make class as final means we cannot extend that class
//if we mark class as final -means restricting our 
	// final method can't be overridden
	// final variable can't be changed
	public static void main(String[] args) {
		final int i = 4;// value cannot be changed ,variable become immutable

		// ACCESS MODEIFIERS
		// DEFAULT-access the method anywhere only within the package
		// public-access this method /variable any where
		// Private-can't access the method/variable outside the class so scope is within
		// class only
		// Protected-variable/method can access by the child class only in the same
		// package
		// if we want to access in other packages then only sub/child classes can access
	}

}

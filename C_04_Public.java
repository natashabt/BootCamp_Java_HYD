//the access level of a public modifiers is everywhere.
//it can be accessed from within the class,outside  the class within the package and outside the package..

package AccessModifiers;


public class C_04_Public extends B {

	public static void main(String[] args) {
		
		C_04_Public obj = new C_04_Public();
		int output = obj.x;
		System.out.println("Value of x is: " + output);
		obj.b1();
		

	}

}

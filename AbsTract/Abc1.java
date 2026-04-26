
package JavaP.AbsTract;
// This program consist of a concrete method with Abstract class.
abstract class Abc {  // Abstract Class
	abstract void mul();  // Abstract Method
	abstract void div();  // Abstract Method
	
	void marks()      // This is a concrete method with non static
	{   
		System.out.println("Marks out");
	}
	static void subject() { // this is static method of concrete type.
		System.out.println("Total Five");
	}	
}
public class Abc1 extends Abc{

	void mul() {
		System.out.println(" Hello ");	
	}

	void div() {
		// TODO Auto-generated method stub
	System.out.println("Lets learn");
	}
	
	public static void main(String[] args) {
		Abc1 n = new Abc1(); // declaring object with className. 
		subject(); // No object is required for the Static method.
		n.marks(); // n is object used for non static method.
	
}

}
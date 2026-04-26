package Inheritance;

public class Mult2 extends Multi1 
{
	
	static void nomination()
	{
		if (age < c) {
			d = Math.subtractExact(c, age);
			System.out.print("You need to wait for " + d + " more year");
		} else {
			e = Math.subtractExact(age, c);
			System.out.print("Thank you for voting for " + +e + " years. Keep up the good work.");
		}
		if (c == age) {
			System.out.println("You just Voted");
		}
	}
		
		public static void main(String[] args) {

			details();
			vote();
			nomination();
	}

}

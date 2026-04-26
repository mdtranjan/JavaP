package Learning_Java;

public class NonStatic {

	void add() {
		int a = 15;
		int b = 2;
		System.out.println("a+b = " + (a + b));
	}

	void mul() {
		int a = 5;
		int b = 10;
		System.out.println("a*b = " + (a * b));
	}

	void rem() {
		int a = 15;
		int b = 2;
		System.out.println("Remainder of a/b = " + (a % b));
	}

	public static void main(String[] args) {
		NonStatic c = new NonStatic();
		c.add();
		c.mul();
		c.rem();
	}

}

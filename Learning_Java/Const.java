package Learning_Java;

public class Const {

	Const() {
		System.out.println("This is Constructor");
	}

	Const(int a) {
		System.out.println("How are you");
	}

	Const(long a, double b, float c) {
		System.out.println("Assigned, Constructed");
	}

	public static void main(String[] args) {
		
		new Const();
		new Const(35);
		new Const(125478587858568l, 85.23, 48.2f);
		//Const a = new Const();
		//Const a1 = new Const(55);
		//Const a2 = new Const(125478587858568l, 85.23, 48.2f);
	}
}

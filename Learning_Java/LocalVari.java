package Learning_Java;

public class LocalVari {

	void add() {
		int a = 10;
		int b = 5;
		int d = a + b;
		System.out.println(d);
	}

	static void sub() {
		int b = 20;
		int e = 2;
		int g = b - e;
		System.out.println(g);
	}

	public static void main(String[] args) {

		LocalVari c = new LocalVari();
		c.add();
		sub();
		//System.out.println(d);
		{

		}
	}
}

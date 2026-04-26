package JavaP.AccessSpecifiers; //  Program within same package same class

 public class ASCla {
public static void main(String[] args) {
	add();
	sub();
	mul();
	div();
}
	public static void add()
	{
		int a = 10;
		int b=20;
		int c= a+b;
		System.out.println("Add value is " +c);
	}
	private static void sub()
	{
		int d = 45;
		int e = 5;
		int f = d-e;
		System.out.println("Sub value is " +f);
	}
	protected static void mul()
	{
		int g = 5;
		int h= 5;
		int i = g*h;
		System.out.println("mul value is " +i);
	}
	 static void div()
	{
		int a = 85;
		int b = 5;
		int c = a/b;
		System.out.println("div value is " +c);
	}
}


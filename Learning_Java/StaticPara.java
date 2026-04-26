package Learning_Java;

public class StaticPara {

	static void add(int a, int b )
	{
		int c = a+b;
		System.out.println("Addition of A and B is "+c);
	}
	
	static void student(String name )
	{
		System.out.println(name);
	}
	static void div(int a, int b )
	{
		int c = b/a;
		System.out.println("Division of B and A is "+c);
	}
	static void rem(int a, int b )
	{
		double c = b%a;
		System.out.println("Remainder of B and A is "+c);
	}
	static void ok( String name1, double h, boolean i )
	{
		
		System.out.println(name1+ h+ i);
	}
	
	public static void main(String[] args) 
	{
		add(10,20);
		student("Maan");
		div(4,35);
		rem(4,35);
		ok("Mudit",1.2,true);
	}
	
}

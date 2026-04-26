package Learning_Java;

public class MOverloading 
{

	static void order(int on, String menu)
	{
		System.out.println(1);
	}
	static void order(int price)
	{
		System.out.println(2);
	}
	
	void order(long num, String placed) // line 26 is not picking this up
	{
		System.out.println(3);
	}
	public static void main(String[] args) 
	
	{
	
		MOverloading z = new MOverloading();
		order(1,"Fast Food");
		order(95);
		z.order((long)7856, "Order Placed");
		
	}
}

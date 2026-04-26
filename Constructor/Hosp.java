package Constructor;

class Hosp1
{

	Hosp1(String a)
	{
		System.out.println("Thank you");
	}
}
	public class Hosp extends Hosp1
{
		Hosp()
	{
		super("Manish");
		System.out.println("Manish");
	}
		public static void main(String[] args)
		{
			new Hosp();
		}
		
}



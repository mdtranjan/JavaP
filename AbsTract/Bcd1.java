package JavaP.AbsTract;
abstract class Bcd2{
	abstract void menu();
	abstract void price();
}

public class Bcd1 extends Bcd2{

	@Override
	void menu() {
		// TODO Auto-generated method stub
		System.out.println("Here is the menu");
	}

	@Override
	void price() {
		// TODO Auto-generated method stub
		System.out.println("Price of each item is listed here");
	}
	public static void main(String[] args) 
	{
		Bcd1 b=new Bcd1();
		b.menu();
		b.price();
	}
}

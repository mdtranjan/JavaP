package Intreface; // Multi level inheritance 
interface SellMango_1 {
	void fruit();
	void eat();
}
interface BuyMango extends SellMango_1 {
	void let();
	void go();
}
public class SellMango implements BuyMango {
	public static void main(String[] args) {
		SellMango m = new SellMango();
		m.fruit();
	}
	@Override
	public void fruit() {
		String a = ("Apple");
		Double b = 165.80;
		System.out.println(a + " is good for health and is " + b + " Rs per Kg");
	}
	@Override
	public void eat() {
		// TODO Auto-generated method stub
	}
	@Override
	public void let() {
		// TODO Auto-generated method stub
	}
	@Override
	public void go() {
		// TODO Auto-generated method stub
	}
}

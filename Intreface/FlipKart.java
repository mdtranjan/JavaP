package JavaP.Intreface;

interface Flipkart_1 {
	void buy();

	void select();
}

public class FlipKart implements Flipkart_1 {
	public static void main(String[] args) {
		FlipKart f = new FlipKart();
		f.buy();
	}

	@Override
	public void buy() {
		String p = ("Banana ");
		double price = 20.50;
		System.out.println("The product and the price is : " + p + price + "/-");
	}

	@Override
	public void select() {
		// TODO Auto-generated method stub

	}
}

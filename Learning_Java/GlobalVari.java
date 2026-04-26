package Learning_Java;

public class GlobalVari {

	public static int a;
	public static String b;

	public static void main(String[] args) {

		a = 35;
		b = "Mudit";
		System.out.println(GlobalVari.a);
		System.out.println(GlobalVari.b);

		{
			System.out.println("My age is " + GlobalVari.a);
		}
	}
}

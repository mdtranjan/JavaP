package StringFunction;

public class SBuilder {
	public static void main(String[] args) {
		StringBuilder a = new StringBuilder("Mudit ");
		a.append(" Ranjan");
		System.out.println(a);
		System.out.println(a.insert(13, " Ambastha"));
		System.out.println(a.delete(13, 22));
		System.out.println(a.reverse());
		
		System.out.println(a.substring(3));
		System.out.println(a.capacity());
		System.out.println(a.replace(2, 4, "India"));
		System.out.println(a.delete(2, 4));
	}

}

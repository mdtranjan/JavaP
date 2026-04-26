package StringFunction;

public class SBuffer {
	public static void main(String[] args) {
		StringBuffer a = new StringBuffer("Mudit ");
		a.append(" Ranjan");
		System.out.println(a);
		System.out.println(a.insert(13, " Ambastha"));
		System.out.println(a.delete(13, 22));
		System.out.println(a.reverse());
		
		StringBuffer b = new StringBuffer("Country");
		System.out.println(b.substring(3));
		System.out.println(b.capacity());
		System.out.println(b.replace(2, 4, "India"));
		System.out.println(b.delete(2, 4));
		
	}
}

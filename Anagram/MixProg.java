package Anagram;

public class MixProg {
	public static void main(String[] args) {
		String a = "I am learing Automation";
		String b = a.substring(1);
		System.out.println(b);
		String c=    a.substring(3,6);
		System.out.println(c);
		String d = a.replace("am", "too am");
		System.out.println(d);
		String e = a.replaceAll("[a-z]", "" );
		System.out.println(e);
		String f = a.substring(4);
		System.out.println(f);
		String g = a.substring(2,6);
		System.out.println(g);
		
		String h = "Mudit";
		boolean k = h.matches("(.)*Mudit");
		System.out.println(k);
		
	}

}

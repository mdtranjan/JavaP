package StringFunction;

public class ChangeCase {
	
	public static void main(String[] args) {
		String a = "mudit";
		String b =  "WELCOME";//(0-W,1-E,2-L,3-C,4-O,5-M,6-E)
		System.out.println(a.toUpperCase());
		System.out.println(b.toLowerCase());
		
	int c = b.length();
			System.out.println("Length of WELCOME is " + c);	
	char d = b.charAt(5);
			System.out.println("Thw 5th word is " +d);
			
	String e = "        How are you";
		System.out.println(e);
		System.out.println(e.trim());
	
	}

}

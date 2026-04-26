package Anagram;

import java.util.Arrays;

public class CompareAna {
	public static void main(String[] args) {
		String a = "cat";
		String b = "act";
		if (a.length()!=b.length()) {
			System.out.println("They are not anagraam");
		}
		else {
			System.out.println("They are Anagram");
		char c[]=a.toCharArray();
				char d[] = b.toCharArray();
				Arrays.sort(c);
				Arrays.sort(d);
				boolean e = Arrays.equals(c,d);
				System.out.println(e);
		}
	}

}

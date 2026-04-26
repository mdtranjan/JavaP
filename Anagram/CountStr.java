package Anagram;

public class CountStr {
	public static void main(String[] args) {
		String a = "I am Learing in Batch@51";
		int d=0; // count of alphabet
		int e=0; // count of digit
		int f=0; // Count of Space
		char b[] = a.toCharArray();
		System.out.println(b);
		for(int i =0 ; i<=b.length-1;i++)
		{
			boolean c= Character.isAlphabetic(b[i]);
			boolean c1= Character.isDigit(b[i]);
			boolean c2= Character.isWhitespace(b[i]);
			if (c== true)
			{
				d++;
			}
		
			if (c1== true)
			{
				e++;
			}
			if (c2== true)
			{
				f++;
			}
			
		}
		int  g=a.length()-(d+f+e); //g = count of special char 
		System.out.println("Count of alphabet " + d);
		System.out.println("Count of digit " +e);
		System.out.println("Count of Space " +f);
		System.out.println("Count of Special Character " +g);
	}

}

package Array;

import java.util.Arrays;

public class CoppyArray {
	
	public static void main(String[] args) {
		
		int a[] = new int [4];
		a[0]=40;
		a[1]=60;
		a[2]=80;
		a[3]=20;
		
		int b[] = new int [a.length];
		int c[] = new int [a.length];
		
		for (int i=0, j=3;i<a.length-1;i++,j--)
		{
			b[i]= a[i];
			c[j] = a[i];
			
		}
		
		System.out.println("Input" + Arrays.toString(a) );
		System.out.println("Coppied" + Arrays.toString(b) );
		System.out.println("Reversed" + Arrays.toString(c) );
	
	
	}
}

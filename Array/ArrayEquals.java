package Array;

import java.util.Arrays;

public class ArrayEquals {
	public static void main(String[] args) {
		int a[]= new int [4];
		a[0]=40;
		a[1]=60;
		a[2]=80;
		a[3]=20;
		
		int a1[]= new int [a.length];
		a1[0] =a[0];
		a1[1] =a[1];
		a1[2] =a[2];
		a1[3] =a[3];
		
		System.out.println(Arrays.toString(a));
		System.out.println(Arrays.toString(a1));
	}

}

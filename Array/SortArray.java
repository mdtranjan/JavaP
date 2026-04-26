package Array;

import java.util.Arrays;

public class SortArray {
	public static void main(String[] args) {
		int []a = new int [5];
		a[0] = 45;
		a[1] = 29;
		a[2] = 5;
		a[3] = 15;
		a[4] = 65;
		Arrays.sort(a);
		System.out.println("Sorted value is "+Arrays.toString(a));
	}

}

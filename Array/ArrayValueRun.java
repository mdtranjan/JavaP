package Array;

import java.util.Scanner;

public class ArrayValueRun {
	static Scanner s = new Scanner (System.in);
public static void main(String[] args) {
	System.out.println("Enter the size of your array: ");
	int a[] = new int [s.nextInt()];
	for (int i=0;i<a.length;i++)
	{
		System.out.println("Enter the value of index 0");
		a[i]= s.nextInt();
	}
}
}

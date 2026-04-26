package Array;

public class Average {
public static void main(String[] args) {
	int[] a = new int [4];
	a[0] = 15;
	a[1] = 26;
	a[2] = 35;
	a[3] = 53;
	
	int b= 0; // Sum
	double c=0; // average
	for(int i =0;i<=3;i++) // for(int i =0;i<4;i++) possible
	{
		b=b+a[i];
		
	}
	System.out.println("Sum of all the number is: " +b);
	c= b/a.length;
	System.out.println("The average of all the number is: " +c );
}
}

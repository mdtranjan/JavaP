package Learning_Java;

import java.util.Scanner;

public class Scanner3 {
	public static Scanner rectangle;
	public static void main(String[] args) {

		
		rectangle = new Scanner(System.in);
	double l,b,area, circum;	

		System.out.println("Enter the length of Rectangle : ");
		l = rectangle.nextDouble();
		

		System.out.println("Enter the breadth of Rectangle : ");
		b = rectangle.nextDouble();
		
		area = l*b;
		System.out.println("The area of Rectangle is :" +area);
		
		circum = 2*(l+b);
		System.out.println("The circumference of Rectangle is :" +circum);	
		
		rectangle.close();
	}	

}

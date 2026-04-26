package Learning_Java;

import java.util.Scanner;

public class Scanner4 {
	public static Scanner square;
	public static void main(String[] args) {

		
		square = new Scanner(System.in);
	double a, area, circum;	

		System.out.println("Enter the side of Square : ");
		a = square.nextDouble();
				
		area = a*a;
		System.out.println("The area of Square is :" +area);
		
		circum = 4*a;
		System.out.println("The circumference of Square is :" +circum);	
		
		square.close();
	}	


}

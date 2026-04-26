package Learning_Java;

import java.util.Scanner;
public class Scanner1 {

	public static Scanner circle;
public static void main(String[] args) {

	
	circle = new Scanner(System.in);
double r, area, circum;	

	System.out.println("Enter the value of Radius : ");
	r = circle.nextDouble();
	
	area = Math.PI*r*r;
	System.out.println("The area of circle is :" +area);
	
	circum = 2 * Math.PI* r;
	System.out.println("The circumference of circle is :" +circum);	
	
	circle.close();
}	
	
	
}

package Learning_Java;

import java.util.Scanner;

public class Scanner2 {
	
	public static Scanner triangle;
public static void main(String[] args) {

	
	triangle = new Scanner(System.in);
double a,b,c,h, area, circum;	

	System.out.println("Enter the base of triangle : ");
	b = triangle.nextDouble();
	

	System.out.println("Enter the hight of triangle : ");
	h = triangle.nextDouble();
	
	System.out.println("Enter the side of triangle : ");
	a = triangle.nextDouble();
	
	System.out.println("Enter the 2nd side of triangle : ");
	c = triangle.nextDouble();
	
	area = 0.5*b*h;
	System.out.println("The area of Triangle is :" +area);
	
	circum = a+b+c;
	System.out.println("The circumference of Triangle is :" +circum);	
	
	triangle.close();
}	

}

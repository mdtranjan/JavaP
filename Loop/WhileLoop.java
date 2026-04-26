package Loop;

import java.util.Scanner;

public class WhileLoop {
	static Scanner s = new Scanner(System.in);
	public static void main(String[] args) {
		int age;
		System.out.println("Enter Your age : ");
		age= s.nextInt();
		
		while (age<18)
		{
		System.out.println("You are under age :"+age );	
		age++;
		}
		
		
	}

}

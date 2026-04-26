package Inheritance;

import java.util.Scanner;

public class Multi {

	static String name; 
	static String address;
	static int age;
	static int c=18; 
	static int d;
	static int e;
	
	static Scanner z = new Scanner(System.in);
	
	//public static void main(String[] args) {
		public static void details()
		{
		System.out.println("Enter your Name : ");
		name=z.next();
		System.out.println("Address : ");
		address=z.next();
		System.out.println("What is Your age : ");
		age=z.nextInt();
		z.close();
	
	}
	
	
}

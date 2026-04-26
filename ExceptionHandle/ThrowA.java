package ExceptionHandle;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ThrowA {
	static Scanner m = new Scanner(System.in);
	
	public static void main(String[] args) throws NullPointerException, InputMismatchException
	{
		System.out.println("Enter your age");
		int age = m.nextInt();
		if(age<18)
		{
			throw new NullPointerException ();
		}
		else {
			throw new InputMismatchException ();
			//System.out.println("You are good to go");
		}
	}

}

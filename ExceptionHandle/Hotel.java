package ExceptionHandle;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Hotel {
	public static Scanner mudit;
	public static void main(String[] args) {
		try {
			Scanner mudit = new Scanner(System.in);
			System.out.println("Enter Your age ");
			int age = mudit.nextInt();
		} catch (InputMismatchException e) {
			Scanner mudit = new Scanner(System.in);
			System.out.println("Enter correct Your age ");
			int age = mudit.nextInt();
			// a= mudit.nextInt();
		}
		try {
			Scanner mudit = new Scanner(System.in);
			System.out.println("What is your Room number ");
			int b = mudit.nextInt();
		} catch (NullPointerException f) {
			Scanner mudit = new Scanner(System.in);
			System.out.println("What is your correct  Room number ");
			int b = mudit.nextInt();
		}
		Scanner mudit = new Scanner(System.in);
		System.out.println("Enter your Name ");
		String a = mudit.nextLine();
		
	}
}

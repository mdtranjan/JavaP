package ExceptionHandle;

import java.util.Scanner;

public class Plus {
	public static void main(String[] args) {
		try {
			Scanner m = new Scanner(System.in);
			System.out.print("Enter numerator: ");
			int num = m.nextInt();
			System.out.print("Enter denominator: ");
			int den = m.nextInt();
			int result = num / den; // Might throw ArithmeticException
			System.out.println("Result: " + result);
			m.close();
		} catch (ArithmeticException e) {
			System.out.println("Error: Division by zero is not allowed.");
			
		}

	}

}

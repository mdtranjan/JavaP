package Learning_Java;
import java.util.Scanner;
public class Inherit1 {
	static int a, b, c;
	static Scanner z = new Scanner(System.in); 
	static void add() {
		
		System.out.println("Enter the value of a ");
		a = z.nextInt();
		System.out.println("Enter the value of b ");
		b = z.nextInt();
		c = a + b;
		System.out.println("The Sum of A and B is : " + c);
	}
	 
	static class Inherit2 extends Inherit1 {
		static void sub() {
			//Scanner z1 = new Scanner(System.in);
			System.out.println("Enter the value of a ");
			a = z.nextInt();
			System.out.println("Enter the value of b ");
			b = z.nextInt();
			c = a - b;
			System.out.println("The Substraction value of A and B is : " + c);
			z.close();
					
		}
		
		public static void main(String[] args) {
			add();
			sub();
			
		}}}

package Learning_Java;

import java.util.Scanner;

public class Inheritabc {

	static String a, f;
	static int b, c, d, e;
	static long g;
	static Scanner z = new Scanner(System.in);

	static void vote() {
		System.out.println("Enter your Name ");
		a = z.nextLine();
		System.out.println("Enter Your age :  ");
		b = z.nextInt();
	}

	static class Inheritabd extends Inheritabc {

		static void notvote() {
			c = 18;
			if (b > c) {
				System.out.println("Congratulations You can Vote ");
			} else if (b <= c) {
				System.out.println("You can not vote");
			}
			z.close();
		}

		public static void main(String[] args) {

			vote();
			notvote();
			if (b < c) {
				d = Math.subtractExact(c, b);
				System.out.print("You need to wait " + d + " more year");
			} else {
				e = Math.subtractExact(b, c);
				System.out.print("Thank you for voting for " + +e + " years. Keep up the good work.");
			}
			if (c == b) {
				System.out.println("You just Voted");
			}
		}
	}
}

package ExceptionHandle;

import java.util.Scanner;

public class ThrFinally1 {
public static void main(String[] args)
{
 Scanner c = new Scanner(System.in);
	
try {
	System.out.println("Enter your age");
	int a = c.nextInt();
	if (a<18) {
		System.out.println("Can not vote"); 
	}
	else {
	int	b= a/0;	
	}
}	
catch (ArithmeticException b)
{
	System.out.println("We should vote");
}
finally
{
	System.out.println("Welcome to Election campaign ");
	}
c.close();
}
}

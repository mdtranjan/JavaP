package MAP;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class AccountByInput {
	static Scanner s = new Scanner(System.in);
	public static void main(String[] args) {
		Map<Integer, String> m = new HashMap<Integer, String>();
		int a,a1,a2,a3;
		String b,b1,b2,b3;
		System.out.println("Enter Your Account Number :" );
	a=s.nextInt();
	System.out.println("Enter Your Name :" );
	b=s.next();
	System.out.println("Enter Your Account Number :" );
	a1=s.nextInt();
	System.out.println("Enter Your Name :" );
	b1=s.next();
	System.out.println("Enter Your Account Number :" );
	a2=s.nextInt();
	System.out.println("Enter Your Name :" );
	b2=s.next();
	System.out.println("Enter Your Account Number :" );
	a3=s.nextInt();
	System.out.println("Enter Your Name :" );
	b3=s.next();	
	m.put(a,b);
	m.put(a1,b1);
	m.put(a2,b2);
	m.put(a3,b3);
	
	System.out.println("Your Details are "+m);
	s.close();
	
		
	}

}

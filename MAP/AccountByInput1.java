package MAP; // wrong code

import java.util.HashMap;
import java.util.Map;

public class AccountByInput1 {

	public static void main(String[] args) {
		Map<Integer, String> m = new HashMap<Integer, String>();
		m.put(12, "Manav");
		m.put(13, "Abhi");
		m.put(14, "Gyan");
		m.put(15, "Rajiv");
		m.put(16, "Sudhir");
		m.put(17, "Adarsh");

		System.out.println("Details of M "+m);
		System.out.println();
		
		boolean a = m.containsKey(017);
		System.out.println("Program on contains Key " + a);
		System.out.println();
		
		boolean b = m.containsValue("Sudhir");
		System.out.println("Program on contains Value " + b);
		System.out.println();
		
		String c = m.get(12);
		System.out.println("Program on Get " + c);
		System.out.println();

		Map<Integer, String> m1 = new HashMap<Integer, String>();

		m1.put(12, "Manav");
		m1.put(13, "Abhi");
		m1.put(14, "Gyan");
		m1.put(15, "Rajiv");
		m1.put(16, "Sudhir");
		m1.put(17, null);

		boolean d = m.equals(m1);
		System.out.println("Verify if M and M1 are equal " + d);
		System.out.println();

		m1.putIfAbsent(17, "Ranjan");
		System.out.println("Program on PutIfAbsent " + m1);

	}
}

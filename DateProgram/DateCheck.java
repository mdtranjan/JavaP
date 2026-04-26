package DateProgram;

import java.util.Date;

public class DateCheck {
	public static void main(String[] args) {
		Date a = new Date();
		System.out.println("Todays Date and current Time is : "+ ""+a);
		String b = a.toString();
		String c = b.substring(7,10); // Date
		System.out.println(c);
		String d = b.substring(3,7);
		System.out.println(d); // Month
		String e = b.substring(b.length()-4); // Year
		System.out.println(e);
		String f = b.substring(11,23); // Time
		System.out.println(f);
		
		Date g = new Date(a.getTime()+(1000*60*60*4));  // 4 hr time ahead.Future time
		System.out.println(g);
		System.out.println();
		
		Date h = new Date(a.getTime()-(1000*60*60*2)); // 2 hr time behind. Past time
		System.out.println(h);
		System.out.println();
		
		Date k = new Date(a.getTime()+(1000*60*60*24*1));  // 1 day ahead.Future date
		System.out.println(k);
		System.out.println();
		
		Date l = new Date(a.getTime()+(1000*60*60*24*4));  // 4 day ahead.Future date.
		System.out.println(l);
		System.out.println();
		
		Date m = new Date(a.getTime()-(1000*60*60*24*4));  // 4 day back.Past date.
		System.out.println(m);
				} 

}

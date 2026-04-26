package StringFunction;

import java.util.ArrayList;
import java.util.Collection;

public class UpString {
	public static void main(String[] args) {
		
		Collection<Integer> a=new ArrayList<Integer>();
		a.add(90);
		a.add(9);
		a.add(89);
		a.add(69);
		a.add(29);
		
		System.out.println(a);
		System.out.println();
		
		a.remove(9);
		System.out.println(a);
		
		Collection<Double> b=new ArrayList<Double>(); //Upcasting
		b.add(5.00);
		b.add(15.09);
		b.add(25.55);
		System.out.println(b);
		System.out.println();
	
		Collection<Character> c=new ArrayList<Character>(); //Upcasting
		c.add('M');
		c.add('U');
		c.add('D');
		c.add('I');
		c.add('T');
	System.out.println(c);
	System.out.println();
	Collection<String> d=new ArrayList<String>(); //Upcasting
	d.add("I am ");
	d.add("Learning Automation");
	d.add("@ GroTechMind in Batch #51");
	System.out.println(d);
	
	}

}

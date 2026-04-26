package Collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Iterator_1 {
	public static void main(String[] args) {
		Collection a= new ArrayList(); // Upcasting
		//<Integer> this is rapper class and due to this it accepts only int values.
		a.add(true);
		a.add("Madan");
		a.add(72.45);
		a.add(45698);
		a.add('A');
		System.out.println(a);
		Iterator i =  a.iterator();
		while(i.hasNext())
		{
			System.out.println(i.next());
		}
	}

}

package List1;

import java.util.HashSet;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Set;

public class SetProgram {
	public static void main(String[] args) {
		Set <Integer> a = new HashSet<Integer>();
		a.add(13);
		a.add(23);
		a.add(33);
		a.add(43);
		a.add(53);
		
		System.out.println(a);
	
		Iterator i = a.iterator();
		while(i.hasNext())
		{
			System.out.println(i.next());
		}
		
		}

}

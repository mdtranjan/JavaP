package List1;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class A_List {
public static void main(String[] args) {
	List<String> a = new ArrayList<String>();
	a.add("Aman");
	a.add("Suman");
	a.add("Madhav");
	a.add("Akshar");
	a.add("Rahul");
	System.out.println(a);
	Iterator i = a.iterator();
	while(i.hasNext())
	{
		System.out.println(i.next());
	}
	System.out.println("List Iteration Starting");
	ListIterator<String> a1 = a.listIterator();
	while(a1.hasNext()) {
		
	System.out.println(a1.next());
	}
	
}
}

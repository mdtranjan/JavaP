package List1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortList {
	public static void main(String[] args) {
		List<String> a = new ArrayList<String>();
		a.add("Aman");
		a.add("Suman");
		a.add("Madhav");
		a.add("Bkshar");
		a.add("Rahul");
		Collections.sort(a);
		System.out.println(a);


}}

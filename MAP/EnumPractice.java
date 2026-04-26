package MAP;

import java.util.Enumeration;
import java.util.Vector;

public class EnumPractice {
	public static void main(String[] args) {
		Vector<String> school = new Vector<String>();
		school.addElement("Name");
		school.addElement("Class");
		school.addElement("Roll");
		school.addElement("Section");
		
		System.out.println(school);
		
		Enumeration<String> v =school.elements();
		while (v.hasMoreElements())
		{
			System.out.println(v.nextElement());
		}
	}

}

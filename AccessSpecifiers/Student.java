package JavaP.AccessSpecifiers;


public class Student {
	
	public static void details() {
	
		String name1 = ("Mudit");
		int roll= 1254;
		
		System.out.println("Your Name is "+ name1 +" and Your Roll Number is " + roll);
	
	}
	
	public static void main(String[] args) {
		Teacher.clas();
		Teacher.mak();
		Teacher.name();
		details();
	}
}

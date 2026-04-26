package JavaP.AccessSpecifiers;

public class Mountain { 
	static              // SIB
	{
		String name = ("Mudit"); 
		int age = 35;
		System.out.println("Your Name is "+ name + "Your age is "+ age );
	}

	{ 					//IIB
		int room = 304;
		int floor = 3;
		System.out.println("Your room number is "+room + " at floor number " + floor);                
	}
	public static void main(String[] args)  //main
	{
	
		System.out.println("Welcome to the world"); 
		new Mountain();
	}
}

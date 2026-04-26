package Constructor;

class SuperCalling1
{

	SuperCalling1()
	{
	System.out.println("Hello");
	}
}
public class SuperCalling extends SuperCalling1
{
 SuperCalling()

 	{
System.out.println("Take care");	
 	}
public static void main(String []args)
{
	new SuperCalling();
}
}


package Constructor;

public class Gmail {
	
	Gmail()
	{
this ("Login");
System.out.println("1");
}
	Gmail(String a){
		System.out.println("2");
	}
	
	Gmail(char b){
		System.out.println("3");
	}
public static void main(String[] args) {
	new Gmail();
}
}


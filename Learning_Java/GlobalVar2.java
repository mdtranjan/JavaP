package Learning_Java;

public class GlobalVar2 {
	
	int a = 20;
	static double c= 9.1;
	public static void main(String[] args) {
		GlobalVar2 g= new GlobalVar2();
		g.a=50;
		System.out.println(g.a);
		c=5.5;
		System.out.println(c);
	}

}

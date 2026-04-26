package Learning_Java;

public class NonStaticPara {
	
			void add(int a, int b )
		{
			int c = a+b;
			System.out.println("Addition of A and B is "+c);
		}
		
		 void sub(int a, int b )
		{
			int c = b-a;
			System.out.println("Substraction of B and A is "+c);
		}
		 void div(int a, int b )
		{
			int c = b/a;
			System.out.println("Division of B and A is "+c);
		}
		 void rem(int a, int b )
		{
			double c = b%a;
			System.out.println("Remainder of B and A is "+c);
		}
		
		public static void main(String[] args) 
		{
			NonStaticPara g=new NonStaticPara();
			g.add(10,20);
			g.sub(20,50);
			g.div(4,35);
			g.rem(4,35);		
		}
	}



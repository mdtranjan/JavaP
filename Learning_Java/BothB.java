package Learning_Java;

public class BothB {
	

		 static void add()
		{
		
			 int a = 15;
			int b = 2;
			System.out.println("a+b = " + (a + b));
		}

		 void mul() 
		{
			int a = 5;
			int b = 10;
			System.out.println("a*b = " + (a * b));
		}

		 
		public static void main(String[] args)
		{
			BothB c = new BothB();
			
			add();
			c.mul();
		}
	
}	


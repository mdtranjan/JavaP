package OverRide;
class Gmail2 {

	 void login()
	 {
		 System.out.println("Enter your Roll number");
	 }
}
	 public class Gmail1 extends Gmail2
	 {
		 void login()
		 
		 {
			 System.out.println("Enter valid Roll code");
			// super.login();
		 }
		
		 public static void main(String[] args) {
		
			Gmail1 g = new Gmail1();
		g.login();	 
			}
		 }
		 


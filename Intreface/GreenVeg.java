package Intreface; // This is multiple level 
interface Veg_1
{
	void method1();
	void method2();
	}
interface Veg_2 
{
	void method3();
	void method4();
	}
public class GreenVeg implements Veg_1, Veg_2
{
	public static void main(String[] args) 
	{
		GreenVeg v= new GreenVeg();
	v.method1();
	v.method4();
	}
	@Override
	public void method3() {
		// TODO Auto-generated method stub
	}
	@Override
	public void method4() {
		int d = 5;
		int e = 6;
		int f = d*e;
		System.out.println("Value of Method 4 is " +f);
	}
	public void method1() {
		int a = 10;
		int b= 20;
		int c= a+b;
		System.out.println("The value of Method 1 is " +c);
	}
	@Override
	public void method2() {
		// TODO Auto-generated method stub
	}
}

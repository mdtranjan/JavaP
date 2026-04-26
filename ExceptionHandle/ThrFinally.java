package ExceptionHandle;
// 1 to 99 count with 2 seconds interval.
public class ThrFinally 
{
 public static void main(String[]args)throws InterruptedException
 
 {
	for(int i=1;i<100;i++ ) 
	{
		System.out.println(i);
		Thread.sleep(2000);
	}
 }

}

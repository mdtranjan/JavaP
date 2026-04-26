package Array;

public class SimpleArray {
public static void main(String[] args) {
	int rollno[] = new int [3];
	try {
	
	rollno[0] = 11;
	rollno[1]=25;
	rollno[2]= 65;
	rollno[3] = 87;
	
		}
catch(ArrayIndexOutOfBoundsException a) {

	for(int i = 0;i<=2; i++)
	{
	System.out.println(rollno[i]);	
	}
}
}
}

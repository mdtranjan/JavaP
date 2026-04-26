package OverRide;

public class ForThis {
String name;
double number;
int grade;
void student_details(String name, double number,int grade) 
{
	this.name=name;
	this.number=number;
	this.grade=grade;
System.out.println("My name is "+name);
System.out.println("Your marks is "+number);
System.out.println("You are in "+grade +" Class");
}
public static void main(String[] args) {
	ForThis f=new ForThis();
	f.student_details("Mahit", 445.5, 3);
	System.out.println(f.name);
	System.out.println(f.number);
	System.out.println(f.grade);
}

}

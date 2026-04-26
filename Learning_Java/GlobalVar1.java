package Learning_Java;

public class GlobalVar1 {
int l = 6;
double b = 3.35d;
float h= 5.40f;
double r = (l*b*h);
static String name = "Volume of Cuboid =";
public static void main(String[] args) {

	GlobalVar1 g = new GlobalVar1();
	System.out.print(name);
	System.out.println(g.r);
	//System.out.println(g.b);
}
}

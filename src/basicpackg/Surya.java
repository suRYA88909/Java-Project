package basicpackg;

public class Surya {

	public static void main(String[] args) {
	System.out.println( "Hello July Batch"); 
	System.out.print("welcome");
	System.out.println(" to java class");
	Surya ob=new Surya();
	ob.add();
	ob.sub();
	ob.div();
	ob.mul();
	
}
public void add()
{
	int a=10,b=20;
	int c;
	c=a+b;
	System.out.println(c);
	
}
public void sub() {
	int a=20,b=15;
	int c;
	c=a-b;
	System.out.println(c);
}
public void div() {
	int a=10,b=15;
	int c;
	c=a/b;
	System.out.println(c);
}
public void mul() {
	int a=13,b=16;
	int c;
	c=a*b;
	System.out.println(c);
}
}

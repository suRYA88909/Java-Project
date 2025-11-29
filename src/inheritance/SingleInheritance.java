package inheritance;

class parent{
	int a;
	
	public void parentMethod()
	{
		System.out.println("Parent Details");
	}
}
class child extends parent
{
	int b;
	public void childMethod()
	{
		System.out.println("Child Details");
	}
}

public class SingleInheritance {

	public static void main(String[] args) {
		child ob=new child();
		ob.childMethod();
		ob.parentMethod();
		
	}

}

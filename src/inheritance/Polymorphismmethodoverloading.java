package inheritance;

public class Polymorphismmethodoverloading {
	public void add() {
		int a=10;
		int b=20;
		int c=a+b;
		System.out.println(c);
	}
	public void add(int a,int b) {
		int c=a+b;
		System.out.println(c);
	}

	public void add(double a,int b) {
		double c=a+b;
		System.out.println(c);
	}
	
	public static void main(String[] args) {
		Polymorphismmethodoverloading ob=new Polymorphismmethodoverloading();
		ob.add();
		ob.add(10, 20);
		ob.add(4.5, 10);
	
		}
		
	}



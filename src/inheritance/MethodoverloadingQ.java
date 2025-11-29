package inheritance;

public class MethodoverloadingQ {
	public void add() {
	int a=15;
	int b=25;
	int c=35;
	int d=a+b+c;
	System.out.println(d);
		
	}
	public void add(int a,int b,int c) {
		int d=a+b+c;
		System.out.println(d);
	}
	
	public void add (double a,int b,int c) {
		double d=a+b+c;
		System.out.println(d);
	}
	
	public static void main(String[] args) {
		MethodoverloadingQ ob=new MethodoverloadingQ();
		ob.add();
		ob.add(15,25,35);
		ob.add(15.0, 25, 35);
	

	}

}

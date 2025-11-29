package basicpackg;

public class Swap {

	public static void main(String[] args) {
		
		int c=20,d=30;
		
		System.out.println("Before swap:c="+c+",d="+d);
		
		c=c+d;//c=20+30=50
		d=c-d;//d=50-30=20
		c=c-d;//c=50-20=30
		
		System.out.println("After swap:c="+c+",d="+d);
				


	}

}

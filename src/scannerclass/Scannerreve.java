package scannerclass;
import java.util.Scanner;


public class Scannerreve {

	public static void main(String[] args) {
		int re=0;

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number to reverse");
		int a=sc.nextInt();
		
		while(a>0)
		{
			int b=a%10;
			re=(re*10)+b;
			a=a/10;
		}
		
		System.out.println("Reverse:"+re);


	}

}

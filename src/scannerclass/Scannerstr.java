package scannerclass;
import java.util.Scanner;

public class Scannerstr {
	public static void main(String[] args)
	{
	Scanner sc=new Scanner(System.in);
	System.out.println("enter first name:");
	String frstName=sc.next();
	System.out.println("enter last name:");
	String lastName=sc.next();
	String fullName=frstName+lastName;
	System.out.println(fullName);
	
	
	
	}

}

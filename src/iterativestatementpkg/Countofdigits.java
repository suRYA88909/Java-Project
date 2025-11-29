package iterativestatementpkg;

public class Countofdigits {

	public static void main(String[] args) 
	{
	int n=4567;
	int count=0;
	while(n>0)
	{
		n=n/10;
		count++;
	}
System.out.println("count of digits in the entered number="+count);

	}

}

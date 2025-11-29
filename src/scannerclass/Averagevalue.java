package scannerclass;
import java.util.Scanner;
public class Averagevalue {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		 int sum = 0;
	        System.out.println("Enter 10 numbers:");
	        for (int i=0;i<10;i++) 
	        {
	            sum += sc.nextInt();
	        }
	        double avg = (double) sum/10.0;
	        System.out.println("Average value:  " + avg);

}


	}



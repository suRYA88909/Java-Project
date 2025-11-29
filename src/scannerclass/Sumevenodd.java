package scannerclass;
import java.util.Scanner;

public class Sumevenodd {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
        int evenSum = 0, oddSum = 0;

        System.out.print("Enter count of numbers: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");
        for (int i=0;i<n;i++)
        {
            int num = sc.nextInt();
            if (num % 2 == 0)
                evenSum += num;
            else
                oddSum += num;
        }
        System.out.println("Sum of even numbers: " + evenSum);
        System.out.println("Sum of odd numbers: " + oddSum);
	}}

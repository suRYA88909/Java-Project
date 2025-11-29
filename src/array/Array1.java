package array;
import java.util.Scanner;

public class Array1 
{

	public static void main(String[] args) {
		

			        Scanner sc = new Scanner(System.in);

			        System.out.print("Enter how many numbers: ");
			        int n = sc.nextInt();

			        int[] arr = new int[n];
			        int pos = 0, neg = 0,zc=0;

			        System.out.println("Enter " + n + " numbers:");
			        for (int i = 0; i < n; i++) {
			            arr[i] = sc.nextInt();

			            if (arr[i] > 0)
			                pos++;
			            else if (arr[i] < 0)
			                neg++;
			            else
			            	zc++;
			            
			        }

			        System.out.println("Positive numbers: " + pos);
			        System.out.println("Negative numbers: " + neg);
			        System.out.println("zero numbers: " + zc);

			       
			    }
			}



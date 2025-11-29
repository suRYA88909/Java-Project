package stringpckg;
import java.util.Scanner;
public class Reverse {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a word: ");
	        String word = sc.next();  // read one word

	        String reverse = "";

	        // reverse using loop
	        for (int i = word.length() - 1; i >= 0; i--) {
	            reverse = reverse + word.charAt(i);
	        }

	        System.out.println("Reversed word: " + reverse);

	        }

}

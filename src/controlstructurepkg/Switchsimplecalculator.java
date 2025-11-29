package controlstructurepkg;

public class Switchsimplecalculator {

	public static void main(String[] args) {
		int a=10;
		int b=5;
		char num=2;
		switch(num)
		{
		case 1:System.out.println("Addition = "+(a+b));
		break;
		case 2:System.out.println("Subtraction ="+(a-b)); 
		break;
		case 3:System.out.println("Multiplication ="+(a*b));
		break;
		case 4:System.out.println("Division ="+(a/b));
		break;
		case 5:System.out.println("Modulus ="+(a%b));
		break;
		default :System.out.println("Invalid choice");
		}
		

	}

}

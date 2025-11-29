package inheritance;

import java.util.Scanner;
interface Banks{
	public void accountDetails();
	void balance();
	void withdraw();
	void deposit();
	
}
class Rbi implements Banks{
	int balance=15000;
	static String bankname="RBI";
	int withdraw;
	int deposit;
	int accountNo;
	Scanner sc=new Scanner(System.in);
	@Override
	public void accountDetails() {
		System.out.println("Enter your account number:");
		accountNo=sc.nextInt();
		System.out.println("Your account details:"+"\n"+accountNo+"\n"+bankname);
		
	}
	@Override
	public void balance() {
		System.out.println("Your current balance is:"+balance);
		
		
	}
	@Override
	public void withdraw() {
		System.out.println("Enter amount for withdrawl:");
		withdraw=sc.nextInt();
		balance=balance-withdraw;
		System.out.println("Your final balance is:"+balance);
		
		
	}
	@Override
	public void deposit() {
	System.out.println("Enter deposit amount:");
	deposit=sc.nextInt();
	balance=balance+deposit;
	System.out.println("Your final balance is:"+balance);
	
		
	}
	
	}

public class InterfaceBank {

	public static void main(String[] args) {
		Rbi ob=new Rbi();
		ob.accountDetails();
		ob.balance();
		ob.withdraw();
		ob.deposit();

	}

}

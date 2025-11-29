package methods;


public class Bank {
	int balance=35000;
	int totalAmount=35000;

	public static void main(String[] args) {
		Bank ob=new Bank();
		ob.display();
		ob.deposit();
		ob.withdraw();
	
		}
	public void display()
	{
		String bankName="State Bank Of India";
		String accHoldName="Surya";
		int accNum=123456789;
		String branch="Kochi";
		
		System.out.println("Name of bank:"+bankName);
		System.out.println("Name of account holder:"+accHoldName);
		System.out.println("Account number:"+accNum);
		System.out.println("Branch Name:"+branch);
		System.out.println("Balance:+balance");
		
	}
	public void deposit()
	{
		int depoAmount=5000;
		int totalAmount=depoAmount+balance;
		balance=balance+5000;
		System.out.println("Newly deposited amount:"+depoAmount);
		System.out.println("Available balance:+totalAmount");
	}
	
    public void withdraw() 
    {
    	int withdrawAmount=2000;
    	int totalAmount=balance=withdrawAmount;
    	System.out.println("Amount withdraw:"+withdrawAmount);
    	System.out.println("Available balance:"+totalAmount);
	
}
	
		
  }
	

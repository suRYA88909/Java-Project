package constructor;

public class Bank {
	
	int Accnum;
	String accHolderName;
	int balance;
	
	public  Bank(int Accnum,String accHolderName,int balance)
	{

	this.Accnum=Accnum;
	this.accHolderName=accHolderName;
	this.balance=balance;
	
	}
	public void display() {
		System.out.println("Account Number:"+Accnum);
		System.out.println("Account Holder Name:"+accHolderName);
		System.out.println("Balance:"+balance);
	}
	
	

	public static void main(String[] args) {
		Bank accnt1=new Bank(12345678,"Anju",50000);
		accnt1.display();
		
		Bank accnt2=new Bank(45678932,"Surya",55000);
		accnt2.display();
		
		Bank accnt3=new Bank(45345678,"Akhil",45000);
		accnt3.display();
		
		
		
		
		
		

	}

}

package basicpackg;

public class Variabletype {
	int stID;// Instance variable
	static String companyName="Luminar";//static variable

	public static void main(String[] args) {
		Variabletype student1=new Variabletype();
		System.out.println(student1.stID=100);
		student1.markDetails();
		
		Variabletype student2=new Variabletype();
		System.out.println(student2.stID=101);
		
		System.out.println(Variabletype.companyName);

	}
	public void markDetails() {
		int mark=100;//local variable
		System.out.println("Mark ="+mark);
		
	}
	

}

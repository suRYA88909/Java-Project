package constructor;

public class ConstructorPgNw {
	int stId;
	String stName;
	
	
	public ConstructorPgNw (int stId,String stName) {
		this.stId=stId;
		this.stName=stName;
	}
   public void display() {
	   
	   System.out.println(stId);
	   System.out.println(stName);
   }
	public static void main(String[] args) {
		ConstructorPgNw ob=new ConstructorPgNw(101,"Surya");
		ob.display();
		//System.out.println(ob.stId);
		//System.out.println(ob.stName);
		
		ConstructorPgNw ob2=new ConstructorPgNw(102,"Akhil");
		ob2.display();
		//System.out.println(ob2.stId);
		//System.out.println(ob2.stName);
		

	}

}

package inheritance;
class Phone
{
	public void callMethod()
	{
	System.out.println("Call");	
	}
}
 class samsung extends Phone
 {
	public void samsungMethod() 
	{
		System.out.println("Samsung features");
	}
 }
 class Iphone extends Phone
 {
	 public void iphoneMethod() {
		 System.out.println("Iphone features");
	 }
 }
public class Hierarchical {

	public static void main(String[] args) {
		samsung ob=new samsung();
		ob.samsungMethod();
		ob.callMethod();
	    Iphone ob2=new Iphone();
		ob2.iphoneMethod();
		ob2.callMethod();
		
		
	}

}

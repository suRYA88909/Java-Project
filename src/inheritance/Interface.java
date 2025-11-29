package inheritance;
interface Bike{
	public void bikespeed();
	public void bikeacceleration();
}
interface Motorbike extends Bike{
	
}
class Splendor implements Motorbike{

	@Override
	public void bikespeed() {
		System.out.println("Splendor bikespeed");
		
	}

	@Override
	public void bikeacceleration() {
     System.out.println("Splendor acceleration");
		
	}
	
	
}

public class Interface {

	public static void main(String[] args) {
	Motorbike ob=new Splendor();
	ob.bikeacceleration();
	ob.bikespeed();
	

	}

}

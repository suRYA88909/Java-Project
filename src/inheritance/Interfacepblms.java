package inheritance;
interface TVRemote{
	public void volumeup();
	public void volumedown();
}
interface SmartTvRemote extends TVRemote{
public void google();
public void youtube();
	
		
	}
class TV implements SmartTvRemote{

	@Override
	public void volumeup() {
		System.out.println("volume up");
		
	}

	@Override
	public void volumedown() {
		System.out.println("volume down");
		
	}

	@Override
	public void google() {
    System.out.println("Playstore");
		
	}

	@Override
	public void youtube() {
		System.out.println("shorts");
		
	}
	
	}

	public class Interfacepblms {
	public static void main(String[] args) {
		SmartTvRemote ob=new TV();
		ob.volumeup();
		ob.volumedown();
		ob.google();
		ob.youtube();

	}

}

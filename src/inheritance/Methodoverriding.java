package inheritance;
class Phone1{
	public void call() {
		System.out.println("Calling");
	}
}
class Redmi extends Phone1{

	@Override
	public void call() {
		System.out.println("Redmi calling");
		super.call();
	}
	
}

public class Methodoverriding {

	public static void main(String[] args) {
		Redmi ob=new Redmi();
		ob.call();

	}

}

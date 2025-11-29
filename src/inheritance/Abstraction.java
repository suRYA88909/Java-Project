package inheritance;
abstract class Car{
	public void speedEngine() {
		System.out.println("Speed of Engine");
	}
	abstract public void Acceleration();
	abstract public void Mileage();
	}


class Swift extends Car{

	@Override
	public void Acceleration() {
		System.out.println("Swift Acceleration");
		
	}

	@Override
	public void Mileage() {
		System.out.println("Swift Mileage");
		
	}
	
	
}
class kia extends Car{

	@Override
	public void Acceleration() {
		System.out.println("Kia Acceleration");
		
	}

	@Override
	public void Mileage() {
		System.out.println("Kia Mileage");
		
	}
	
}

public class Abstraction {

	public static void main(String[] args) {
		Car ob=new Swift();
		ob.Acceleration();
		ob.Mileage();
		ob.speedEngine();
		
		Car ob1=new kia();
		ob1.Acceleration();
		ob1.Mileage();
		ob1.speedEngine();
		

	}

}

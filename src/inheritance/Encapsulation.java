package inheritance;

class student{
	private int stId;
	private String stName;
	public int getstId()
	{
		return stId;
	}
	public int getStId() {
		return stId;
	}
	public void setStId(int stId) {
		this.stId = stId;
	}
	public String getStName() {
		return stName;
	}
	public void setStName(String stName) {
		this.stName = stName;
	}
	
}

public class Encapsulation {

	public static void main(String[] args) {
	student ob=new student();
	ob.setStId(101);
	System.out.println(ob.getstId());
	
	student ob1=new student();
	ob.setStName("Surya");
	System.out.println(ob.getStName());
	
	
	

	}

}

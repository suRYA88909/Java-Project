package inheritance;
class Student extends Person {
	   
	int student_id;
	
	public void display_students() {
		System.out.println("Name of student:"+name);
		System.out.println("Age:"+age);
		System.out.println("student_id:"+student_id);
		
	}
}

public class Person {
	String name;
	int age;
	
	public static void main(String[] args) {
		Student ob=new Student();
		ob.name="Akhil";
		ob.age=23;
		ob.student_id=124;
		ob.display_students();
	}
}


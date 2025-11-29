package inheritance;
class Member 
{
    String Name;
    int Age;
    String PhoneNumber;
    String Address;
    int Salary;
    
    public void printDetails() 
    {
        System.out.println("Name: "+ Name);
        System.out.println("Age: "+ Age);
        System.out.println("Phone Number: "+ PhoneNumber);
        System.out.println("Address: "+ Address);
        System.out.println("Salary: "+ Salary);
    }
}

class Employee extends Member {
    String specialization;

    void printEmployeeDetails() {
        printDetails();
        System.out.println("Specialization: "+ specialization);
    }
}

class Manager extends Member 
{
    String department;

    void printManagerDetails() 
    {
        printDetails();
        System.out.println("Department: "+ department);
    }
    
    public class HierachicalQ1{

 public static void main(String[] args) 
	{
		
		Employee ob = new Employee();
        ob.Name = "Surya";
        ob.Age = 28;
        ob.PhoneNumber = "9876543210";
        ob.Address = "123, Green Street";
        ob.Salary = 45000;
        ob.specialization = "Software Development";

        Manager ob2 = new Manager();
        ob2.Name = "Anjana";
        ob2.Age = 35;
        ob2.PhoneNumber = "9123456780";
        ob2.Address = "456, Blue Avenue";
        ob2.Salary = 75000;
        ob2.department = "IT Management";

        System.out.println("Employee Details");
        ob.printEmployeeDetails();

        System.out.println("Manager Details ");
        ob2.printManagerDetails();
   
	}

}}
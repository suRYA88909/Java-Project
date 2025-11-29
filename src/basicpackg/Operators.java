package basicpackg;

public class Operators {
	
 public static void main(String[] args) {
	 System.out.println("--------Arithmetic Operators-------");
	 int a=10,b=10;
	 System.out.println("a+b="+(a+b));
	 System.out.println("a-b="+(a-b));
	 System.out.println("a*b="+(a*b));
	 System.out.println("a/b="+(a/b));// Quotient
	 System.out.println("a%b="+(a%b));// Reminder
	 
	 
	 System.out.println("--------Assignment Operators-------");
	 int c=a;
	 System.out.println("a+b="+(a+b));// a=a+b a=20+10=30
	 System.out.println("a-b="+(a-b));// a=a-b a=30-10=20
	 
	 System.out.println("--------Relational Operators-------");
	 int a1=20,a2=30;
	 System.out.println("a1==a2"+(a1==a2));//false
	 System.out.println("a1!=a2"+(a1!=a2));//true
	 System.out.println("a1<a2"+(a1<a2));//true
	 System.out.println("a1>a2"+(a1>a2));//false
	 System.out.println("a1<=a2"+(a1<=a2));//true
	 System.out.println("a1>=a2"+(a1>=a2));//false
	 
	 System.out.println("--------Logical Operators-------");
	 String un="abc";
	 String pwd="abc124";
	 
	  System.out.println((un=="abc")&&(pwd=="abc124"));//true
	  System.out.println((un=="abcd")&&(pwd=="abc124"));//false
	  System.out.println((un=="abc")||(pwd=="abc124"));//true
	  System.out.println(!(un=="abc"));//false
	  
	  System.out.println("--------Unary Operators-------");
	//  ++--->increment by 1
	//  -- --->decrement by 1
	  
	  int u=27;
	  System.out.println(u++);//post increment
	  System.out.println(u);
	  System.out.println(++u);//pre-increment
	  
	  System.out.println(u--);//post decrement
	  System.out.println(u);
	  System.out.println(--u);//pre-decrement
	 
	 
	 
	 
	 }

}

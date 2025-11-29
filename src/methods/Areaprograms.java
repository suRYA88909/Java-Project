package methods;

public class Areaprograms {

	public static void main(String[] args) 
	{
		Areaprograms ob=new Areaprograms();
		ob.triangleArea();
		int sa=ob.square(5);
		System.out.println(sa);
		ob.rectarea(5,4);
		double s=ob.circle(5);
		System.out.println("Area of circle ="+s);
		
		}
      public void triangleArea()
   {
	int b=10, h=5;
	double c=0.5*b*h;
	System.out.println("Area of triangle ="+c);
  }
      public int square(int a)
      {
    	  int area=a*a;
    	  return area;
      }
      //without return type and with arguments
      public void rectarea(int l,int b)
      {
    	  int area=l*b;
    	  System.out.println(area);
    	  
      }

         public double circle(double r)
      {
    	  double m=3.14;
    	  double d=r*r;
    	  double a=m*d;
    	  return a;
    	  
      }}
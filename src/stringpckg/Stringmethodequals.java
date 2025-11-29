package stringpckg;

public class Stringmethodequals {

	public static void main(String[] args) {
		String s="Hello World";
		String s1="hello";
		String s2="HELLO";
		
		//equals
		
		System.out.println(s.equals(s1));
		System.out.println(s1.equals(s2));
		System.out.println(s1.equalsIgnoreCase(s2));
		
		//concatenate
		
		System.out.println(s1.concat(s2));
		System.out.println(4+6+s2+5+8);
	
		//contains
		
		System.out.println(s.contains("abc"));
		
		
		//startsWith & endsWith
		
		
		System.out.println(s.startsWith("Hello"));
		System.out.println(s.endsWith("world"));
		
		//toUppercase & toLowercase
		System.out.println(s1.toUpperCase());
		System.out.println(s1.toLowerCase());
		
		//charAt
		System.out.println(s.charAt(1));
		
		//trim
		
		String s3="          World";
		System.out.println(s3.trim());
		
		//length
		System.out.println(s2.length());
		
		//replace
		System.out.println(s.replace("Hello","Hai"));
		
		//toCharArray
		
		String s4="Hai October";
		char[] c=s4.toCharArray();
		for(char a:c)
		{
			System.out.println(a);
		}
		
		//split
		
		String st="New String Methods";
		
		String[] stArray=st.split(" ");
		for(String temp:stArray)
		{
			System.out.println(temp);
		}
			
			

	}

}

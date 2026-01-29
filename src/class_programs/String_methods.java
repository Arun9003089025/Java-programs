package class_programs;

public class String_methods {

	public static void main(String[] args) {
		
		// two ways we inilize string
		String s = "Welcome";
		String s1=new String("Welcome");
		System.out.println(s);
		System.out.println(s1);
		
		//lenght() - returns length of the string
		
		String s2="Arun";                       
		int b=s2.length();                   
		System.out.println(b);
		    // or 
		String s3="Anis Fathima";
		System.out.println(s3.length());
		
		//concat() - join string
		
		String s4="Java";
		System.out.println(s.concat(s4));
		System.out.println(s4.concat(" "+s2));
		System.out.println(s1+" "+s2.concat(" "+s3));
		
		//trim() - remove spaces right right and left side
		
		String s5="     Arun     ";
		System.out.println(s5.trim());
		//charAt() - returns a character based on index.index starts from 0
		System.out.println(s.charAt(3));   //c
		System.out.println(s.charAt(5));  //m
		
		//contains() - returns true/false
		//check a string is part of the main string
				 System.out.println(s5.contains("A"));
				 System.out.println(s5.contains("a"));

					
					System.out.println(s.contains("wel"));  //true
					System.out.println(s.contains("Come")); //false
					System.out.println(s.contains("come")); //true
					System.out.println(s.contains("welome")); //false
					
					
					//equals() , equalsIgnoreCase()  - compare 2 strings
					// returns true/false
					
					s1="welcome";
					s2="welcome";
					
					System.out.println(s1.equals(s2)); // true
					System.out.println(s1.equals("Welcome"));  //false
					
					System.out.println(s1.equalsIgnoreCase("Welcome"));  //true
				 
				 
	}

}

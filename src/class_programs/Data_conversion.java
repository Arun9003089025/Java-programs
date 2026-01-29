package class_programs;

public class Data_conversion {
	public static void main(String[] args) {
		// converting Non primitive data type to primitive data type.
		// Scenario 1: String ---> int,double,boolean,char(Not possible)
		
	//	String--> int
		String s="Arun"; // cannot convert into number
		
		//converting String to int
		String s1="10";
		String s2="200";
		
		int sum=Integer.parseInt(s2)+Integer.parseInt(s1);
		System.out.println(sum);
	
		//converting String to double
		String s3="10.5";
		String s4="20.1000";
		
	double sum1=Double.parseDouble(s4)-Double.parseDouble(s3);
	System.out.println(sum1);
		
	// converting String to boolean
	
	String s5="welcome"; //cannot convert since boolean cxan hold only true or false
	String s6="true";
	
	boolean b=Boolean.parseBoolean(s6);
	System.out.println(s6);
	
	// converting String to Character
	
	String s7="A"; //cant convert into character Since data loss will happen
	
	
	// converting primitive data type to non-primitive data type.
	// Scenario 2:  int,double,boolean,char  ---> String
	
	int x=100;
	String s8=String.valueOf(x);
	
	double s9=20.5566;
	String a= String.valueOf(s9);
	
	
	char c='b';
	String s10=String.valueOf(c);
	
	// scenario 3 - int to double
	
	int y=100;
	double e=y;
	
	
	}

}

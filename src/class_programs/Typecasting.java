package class_programs;

public class Typecasting {
 public static void main(String[] args) {
	
	 // upcasting Smaller to higher --- no need to mention implicitly done
	 
	 int i =100;
	 long l=i;
	 System.out.println(l);
	 
	 // downcasting higher to smaller -- no need to mention explicitly
	 
	 long s=2000000;
	 int y =(int)s;
	 
	//upcasting -automatic  ---- smaller to larger
		/*int intvalue=100;
		long longvalue=intvalue;
		System.out.println(longvalue);
		*/
		
		//float floatvalue=10.5F;
		//double doublevalue=floatvalue;

	//downcasting - manually ---larger to smaller
	
		//long longvalue=10000;
		//int intvalue=(int)longvalue;
		
		//double doublevalue=125.55;
		//float floatvalue=(float) doublevalue;
		
	//example1
	/*int i=100;
	double d=i;  //upcasting
	System.out.println(d);  //100.0
	*/
	
	//Example2
	
	double d=10.5;
	int z=(int)d;  // downcasting
	
	System.out.println(z);
	
	
	 
}
}

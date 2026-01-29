package class_programs;

class parent {
	
	String name ="Arun";
	
	void m1() {
		System.out.println("Hi from m1 method");
	}
}
class child extends parent{
	
	int i =100;
	
	void m2() {
		System.out.println("Hi from m2 method");
	}
}
public class UpAndDownCastingObjects {
	
    public static void main(String[] args) {
	
    	//Scenario 1
    	child c=new child();
    	System.out.println(c.name); // parent
    	c.m1(); //parent
    	System.out.println(c.i);  //child
    	c.m2(); // child
    	

		//Scenario 2
		parent p=new child();  //upcasting
		System.out.println(p.name); //Parent
		p.m1();  //Parent
		
		//System.out.println(p.id);  //we cannot access
		//p.m2(); //we cannot access
		
		
		//Scenario 3
		child a=(child) new parent(); //Invalid casting as per Rule3 of type casting.Throws run time exception.
		System.out.println(a.name);
		System.out.println(a.i);
		
}
}

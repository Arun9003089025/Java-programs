package class_programs;
 
class C{
	String name="arun";
	
	int m1(int b) {
		return b;
	}
	void display() {
		System.out.println("hi from C class");
	}
}

class D extends C{
	String name ="Arun";


	void display_method() {
		super.display();
		System.out.println(super.name);
	}
	double m2(double c) {
		return c;
	}
}
public class Super_keyword {
	public static void main(String[] args) {
		 D obj = new D();
		obj.display_method();
		
	}

}

// to call variable from parent class we wl use in the print stmt
// to call method we use super.method_name.
// in java always parent class constructor is called then child calss constructor will execute 

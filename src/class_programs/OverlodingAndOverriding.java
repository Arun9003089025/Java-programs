package class_programs;

class Arun{
	
	void m1(int a) {
		System.out.println(a);
	}
	
	void m2(int b) {
		System.out.println(b);
	}
}

class B1 extends Arun{
	void m1(int a) {       // overriding
		System.out.println(a*a);
	}
	void m2(int b) {        // overriding
		System.out.println(b*b);
	}
	void m2(int c,int d) {
		System.out.println(c+d);
	}
}
public class OverlodingAndOverriding {
	public static void main(String[] args) {
		B1 ob= new B1();
	    ob.m1(10);
	}
    
}
//overriding is possible only with multiple class
//we should not change the signature of the method we should only change the body of the method.
//method names are same belongs to inheritance.
//overriding is not possible in single class because we cant create duplicate methods which has same method signature

//overloading is possible in single and multiple classes
//we should change the signature the method 
//method name should be same belongs to polymorphism and inheritance 

package class_programs;

interface i{
	int a=10;
	int c=200;
	
	void m4();
	
	static void m1() {
		System.out.println("hi from interface");
	}
	
	default void m2() {
		System.out.println("i am default method from interface");
	}
	
	static void m3() {
		System.out.println("i am static method in interface");
	}
	
}

public class interface_ implements i {
	public void m4() {
		
	}
	 void m3() {
		System.out.println("i am ns method from class");
	}
//	 public void m2() {
//			System.out.println("i am m2 method from class");
//		}
	
	public static void m1() {
		System.out.println("hi from class");
	}
	
	public static void main(String[] args) {
		interface_ obj=new interface_();
		i ab=new interface_();
	
		int a=100;
		
		obj.m1();
		i.m1();
		System.out.println(obj.a);//y the output is 10 it should be 100
		System.out.println(a);
		System.out.println(ab.a);
		i.m3();
		obj.m3();
		ab.m2();
		obj.m2();
	}

}
//1) An interface is a blue print of class.
//2) Interface contains final & Static variables.
//3) Interface contains abstract methods.( also allowed default methods & Static methods from java8 onwards)
//4) An abstract method is a method contains signature but not body(Un-implemented method).
//5) Methods in interface are public.
//6) Interface supports the functionality of multiple inheritance.
//7) We can define interface with interface keyword.
//8) A class extends another class, an interface extends another interface but a class implements an interface.
//9) We can create Object reference for Interface but we cannot instantiate interface.

//if we call lyk ts we wl get error ab.m1(); 
 // the static method of interface i can only be accessed as i.m1
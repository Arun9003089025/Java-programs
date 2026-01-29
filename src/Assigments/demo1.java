package Assigments;

public class demo1 {
	int a=5;
	double b=4;
	
	demo1(){
		System.out.println("Hi from default const" );
	}
	public static void main(String[] args) {
		System.out.println("hi from main");
		demo1 ref = new demo1();
		System.out.println(ref);
		System.out.println("bye from main");
	}
	
	{
		System.out.println("Hi from NSMI");
	}

	void demo1() {
		System.out.println("Hi i am NS method");
	}
}

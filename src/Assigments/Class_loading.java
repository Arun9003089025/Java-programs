package Assigments;

public class Class_loading {
	
	static int a=10;
	static{
		System.out.println(a);
	}
	int b=20;
	
	static {
		System.out.println("hi from static 1");
	}
	
	{
		System.out.println("hi from NS 1");
	}
	{
		System.out.println(b );
	}
	
	static int m1(int a , int b) {
		System.out.println("hi from m1");
		return a+b;
	}
	void m2() {
		System.out.println("hi from NS m2");
	}
	public static void main(String[] args) {
		Class_loading ab = new Class_loading();
		System.out.println(m1(1,2));
	}
	
	
	
//Class loading:pg:164 always before executing the main method all static single and multiline inilizers only will execute not static methods.
//	Object loading: pg:184
//while creating object ie. Class_loading ab = new Class_loading(); default constructor wl invoke implicitly
//and load instructor wl be present in the default const it will execute all Non static single and multiline inilizers
//will execute from top to btm approach and then execute the remaining code
}

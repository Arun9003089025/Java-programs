package class_programs;

public class Method_overloading {
	int a=10,b=20;
	
	void sum() {
		System.out.println(a+b);	
	}

	void sum(int x , int y) {
		System.out.println(x+y);	
	}
	
	void sum(double x , double y) {
		System.out.println(x+y);	
	}
	void sum(int x , double y) {
		System.out.println(x+y);	
	}
	void sum(String a , char b) {
		System.out.println(a+b);	
	}
	
	
	public static void main(String[] args) {
		Method_overloading a= new Method_overloading();
		
		a.sum(2,2.2);
		a.sum();
		a.sum("Arun",'s');
	}
	
}

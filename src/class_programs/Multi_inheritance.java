package class_programs;



class c1 {
	int a=100;
	void m1() {
		System.out.println("hi from m1 method");
	}
}
class c2 extends c1{
	
	int b;
	void m2() {
		System.out.println("hi from m2 method");
		int a=b=200;
		System.out.println(a);
		System.out.println(b);System.out.println("hi");
	}
	
}
class c3 extends c2{
	
	int c;
	void m3() {
		System.out.println("hi from m3 duplicate method");
		
		
	}
}


public class Multi_inheritance {
	public static void main(String[] args) {
		c3 m= new c3();
		m.m1();
		m.m2();
		m.m3();
		
		
	}

}

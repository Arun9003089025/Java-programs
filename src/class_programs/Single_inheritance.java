package class_programs;

public class Single_inheritance {
	
	int a;
	void m1() {
		System.out.println("Hi i am m1 method");
		
	}

}

class b extends Single_inheritance {
	
	int b;
	void m2() {
		System.out.println("hi i am m2 method");
		System.out.println(b);
		System.out.println(a);
	}
}

class cd{
	 public static void main(String[] args) {
		 {
				b ab = new b();
				
				ab.m2();
				ab.b=300;
				ab.a=100;
				
				ab.m1();
				ab.m2();
				
				
			}
			
	}
}

package class_programs;

public class This_keyword {
	
	int a,b;
//	// method
//	void m1(int a,int b) {
//		this.a=a;
//		this.b=b;
//	}
	//method
	void print() {
		System.out.println(a+"   "+b);
	}
	//constructor
	This_keyword(int a, int b){
		this.a=a;
    	this.b=b;
	}
	
	public static void main(String[] args) {
		This_keyword b=new This_keyword(10,20);
		b.print();
	}
	
	

}

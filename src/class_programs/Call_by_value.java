package class_programs;

public class Call_by_value {
	
	void m1(int a) {
		a =a+10;
		System.out.println(a);
	}
	public static void main(String[] args) {
		
		Call_by_value t = new Call_by_value();
		int a =100;
		System.out.println(a);
		t.m1(a);
		System.out.println(a);
	}

}

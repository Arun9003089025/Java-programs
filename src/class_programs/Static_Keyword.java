package class_programs;

public class Static_Keyword {
	 static String a = "Arun";
	static  int sal = 10000;
	int att = 10;
	 
	 static void m1() {
		 System.out.println(a);
		 System.out.println(sal);
		 //System.out.println(st.att);
	 }
	 
	 void m2() {
		 System.out.println(a);
		 System.out.println(sal);
		 System.out.println(att);
	 }
	 
	 
	 public static void main(String[] args) {
		 Static_Keyword st = new Static_Keyword();
		System.out.println(st.att); 
		 m1();
		 st.m2();
		
	}

}

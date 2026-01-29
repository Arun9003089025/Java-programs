package Assigments;

public class test {
	static double a=80;
	static boolean b=false;
	 public static void main(String[] args) {
		System.out.println("Hi i am main");
		double res = add(1,3);
		System.out.println(res);
		System.out.println(add(1,3));
		System.out.println("bye from main");
	 }
	
	public  static int add(int c,int d) {
		 System.out.println("Hi from add");
		 System.out.println("Bye from add");
		 return c+d;
	 }
	static {
		int e=15;
		System.out.println(e);
	}
}
	 




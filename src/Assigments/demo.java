package Assigments;

public class demo {
 demo(){
	 System.out.println("hi iam no arg const");
 }
 demo(double b){
	 super();
	 System.out.println("hi iam arg const");
	 System.out.println(b);
 }
 public static void main(String[] args) {
	//demo a = new demo();
	demo a1 = new demo(45);
	System.out.println("bye main");
}
}

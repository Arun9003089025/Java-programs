package class_programs;

public class Constructor_overloading {
	int a,b,c;
	
	Constructor_overloading(){
		a=b=c=20;
	}
	
	Constructor_overloading(int a,int b, int c){
//		this.a=a;
//		this.b=b;
//		this.c=c;
		System.out.println(a*b*c);
	}
	

	Constructor_overloading(int b, int c){
		System.out.println(b*c);
	}

	Constructor_overloading( int c){
		System.out.println(c);
	}
public static void main(String[] args) {
	Constructor_overloading co=new Constructor_overloading(10,20,10);//1
	
}
}

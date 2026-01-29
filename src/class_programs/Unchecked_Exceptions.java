package class_programs;

import java.util.Scanner;

public class Unchecked_Exceptions {

	public static void main(String[] args) {
		 System.out.println("program started");
		 Scanner sc=new Scanner(System.in);
//		// Example 1
//		
//		 System.out.println("Enter a value");
//		 double a=sc.nextInt();
//		 System.out.println(100/a);  // ArithmeticException
//		 
		 // Example 2
//		 int a[]=new int[5];
//		 System.out.println("Enter value from 0-5");
//		int array= sc.nextInt();
//		System.out.println("Enter value");
//		int value = sc.nextInt();
//		a[array]=value; //ArrayIndexOutOfBoundsException
//		System.out.println(a[array]);
//		
		
//	//	Example 3 
//		 String s= "Welcome";
//		 int val=Integer.parseInt(s);   //NumberFormatException
//		 System.out.println(val);

		 
		 //Example 4
		 
		 String b = null;
		 try {
		 System.out.println(b.length()); //NullPointerException
		 }
		 catch (Exception e) {
			System.out.println("invalid data");
		}
		 System.out.println("program is completed........");
	}

}


 // there are n number of unchecked exceptions
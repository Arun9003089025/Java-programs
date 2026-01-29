package class_programs;

import java.util.Scanner;

public class primenumber {
	
		public static void main (String[]args){

		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a number");
		int number = sc.nextInt();
		boolean isprime=isprime();
		if (isprime){
		System.out.println(number+"is a prime numbert");
		}else{System.out.println(number+ "is not aprime number");
		}


}

		private static boolean isprime() {
			// TODO Auto-generated method stub
			return false;
		}

		
}

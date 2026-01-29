package class_programs;

import java.util.Scanner;

public class Find_duplicate_in_Array {
	public static void main(String[] args) {
		 Scanner sc= new Scanner (System.in);
		 System.out.println("Enter the value");
		 int user = sc.nextInt();
		 int a[]= {20,30,10,20,40,20,40};
		 int dup = 0;
		 for(int arr:a) {
			 if(user == arr) {
				 dup++;
			 }
		 }
	
		 System.out.println(dup);
	}

}

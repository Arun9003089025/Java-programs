package class_programs;

import java.util.Scanner;

public class Searching_elementin_Array {
	public static void main(String[] args) {
		int a[]= {10,20,60,30,40,50};
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter a number");
		int user =sc.nextInt();
		boolean not_found = false;
		
		for(int value:a) {
			if(user==value) {
				System.out.println("number is found in an array");
				not_found= true;
	                break;
			}
	                }
		
		if(not_found == false) {
			System.out.println("number is not found in an array");
		}
		
	}
	
}



package class_programs;

import java.util.Scanner;

public class find_numOf_odd_even_numbers_inArray {
	public static void main(String[] args) {
 	int a[]= {5,15,10,20,35};
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the number");
		int user=sc.nextInt();
		
		int even =0;
		
		int odd =0 ;
		
		for(int value:a) {
			if(value%2==0) {
				even++;
				}
			else {
				odd++;
				}
		}
		System.out.println("number of even numbers present in a array: "+even);
		
		System.out.println("number of odd numbers present in a array:  "  +odd);
			
		}
		
	}



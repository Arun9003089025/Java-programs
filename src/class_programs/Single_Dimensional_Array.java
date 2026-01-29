package class_programs;

public class Single_Dimensional_Array {
	public static void main(String[] args) {
		
		// Declare and add values into array
		int a[]= {10,20,30,40,50};
		
		// Find size of an array
		System.out.println(a.length);
		
		//Read single value from array
		System.out.println(a[3]);
		
//		// Read multiple values from an array
		// for each loop
//		for(int i : a) {
//			System.out.println(i);
//		}
		// for loop
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
		
	}

}

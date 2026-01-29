package class_programs;

public class Two_dimensional_Array {
	public static void main(String[] args) {
		// Declare and add values into array
		
		int a[][]= {{100,200,700,500},{30,400},{500,600}};
				
				
				// Find size of an array
		System.out.println(a.length); // returns number of rows
		System.out.println(a[0].length); // returns number of rows in the specific columns
				
				
				//Read single value from array
				System.out.println(a[0][3]);
				
//				// Read multiple values from an array
				// for loop
				for(int i=0;i<=a.length-1;i++) {
					for (int j=0; j<=a[i].length-1 ;j++) {
						System.out.print(a[i][j]+"   ");
					
					} 
					System.out.println();
				}
//				
//				
				// for each loop
				for(int arr[]:a) {
					for(int ab: arr)
						System.out.println(ab);
				}
				
	}

}

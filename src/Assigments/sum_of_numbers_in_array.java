package Assigments;

public class sum_of_numbers_in_array {
	public static void main(String[] args) {
		int a[]= {6,7,8,9,10};
    	int sum=0;
    	
    	// for loop
	for(int i=0;i<=a.length-1;i++) {
		sum=sum+a[i];
	}
	System.out.println(sum);
		
		
//		// for each loop
//    	for(int i:a) {
//			sum=sum+i;
//			}
//		System.out.println(sum);
	}

}

package Assigments;

public class shop {
     String brand;
	 int size;
	 double price;
	
	void slipperdetails() {
		 System.out.println("The name of the brand is : "+brand);
		 System.out.println("The size of the slipper is : "+size);
		 System.out.println("The price of the slipper is : "+price);
	 }
	 
	 shop(String brand,int size,double price){
//		 this.brand=brand;
//		 this.size=size;
//		 this.price=price;
	 }
	 public static void main(String[] args) {
		shop s= new shop("VKC",9,500);
		s.slipperdetails();
		
	}

}

package class_programs;

public class Wrapper_class {
	public static void main(String[] args) {
		
		// converting primitive type to object type  is called Autoboxing
		
		int a=10; // primitive
		Integer b=a; // object

		int k =a; // converting object to primitive
		int l =b;  // converting object to primitive
		
		double d =20.5555;  // primitive
		Double c=d;  // object
		
		// converting object type to primitive type  is called Unboxing
		
		Integer i =500; // object
		int j=i;  // primitive
	}
}

//collections dont accept primitive data so we need to change the primitive data to object type in order to use or store in collection
// every primitive has object class

//if we are not using any collections we can go with primitive type
// 



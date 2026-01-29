package class_programs;

public class Methods_main {

	public static void main(String[] args) {
		Methods m= new Methods();
		
		m.m1();
		
		// we can diretly print method which returns value in print stmt or
		//we can store them in a container and then we can print 
		System.out.println(m.m2());
		int a=m.m2();
		System.out.println(a);
		
		m.m3("fathima");
		
		System.out.println(m.m4('A'));
	double c =m.m4('A');
	System.out.println(c);

	}

}

package class_programs;

public class OOPS_classandobjects {
	
	int eid;
	int sal;
	String emp_name;
	String role="associate quality services";
	
	void display() {
		System.out.println(eid);
		System.out.println(sal);
		System.out.println(emp_name);
		System.out.println(role);
	}

	public static void main(String[] args) {
		
		OOPS_classandobjects a = new OOPS_classandobjects();
		a.eid=100;
		a.sal=10000;
		a.emp_name="Arun";
		a.display();
		
		OOPS_classandobjects b = new OOPS_classandobjects();
		
		b.eid=200;
		b.sal=30000;
		b.emp_name="gokul";
		b.role="accountant";
		b.display();

	}

}

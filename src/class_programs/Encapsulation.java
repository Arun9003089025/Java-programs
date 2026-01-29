package class_programs;

public class Encapsulation {
	private String name;
	private int Accno;
	private double bal;
	
	void m1(String sname ,int acno,double b) {
		
	}
	

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAccno() {
		return Accno;
	}

	public void setAccno(int accno) {
		Accno = accno;
	}

	public double getBal() {
		return bal;
	}

	public void setBal(double bal) {
		this.bal = bal;
	}
	public static void main(String[] args) { 
		Encapsulation a = new Encapsulation();
		// setting the data 
		a.setAccno(12345);
		a.setName("Arun");
		a.setBal(10000);
		//getting the data
		System.out.println(a.getName());
		System.out.println(a.getAccno());
		System.out.println(a.getBal());
	}

}

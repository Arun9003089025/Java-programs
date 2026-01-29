package class_programs;

public class Student {
	int sid;
	String sname;
	char grade;
	
	void printdata() {
		System.out.println(sid+"    "+sname+"  "+grade);
	}
	
	void studata(int id,String name,char sgrade){
		sid=id;
		 sname=name;
	     grade = sgrade;
	}

	Student(int id,String name,char sgrade){
		sid=id;
		 sname=name;
	     grade = sgrade;
		
	}
}

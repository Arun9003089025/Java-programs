package class_programs;

import java.util.Arrays;

public class Reverse_String {
	public static void main(String[] args) {
		
		// method 1:
		String s = "Arun";
		for(int i=s.length()-1;i>=0;i--) {
			System.out.print(s.charAt(i));
		}
			// method 2:
			String S="JAVA";
			
			char[]a=S.toCharArray();
			System.out.println("");
			System.out.println(Arrays.toString(a));
			for(int i=a.length-1;i>=0;i--) {
				System.out.print(a[i]);
			}
			
			// method 3
			 StringBuffer sb=new StringBuffer("Welcome");
			 System.out.println("");
			System.out.println(sb.reverse());
			
			// method 4
			 StringBuilder s1=new StringBuilder("copypaste");
			System.out.println(s1.reverse());
	}

}

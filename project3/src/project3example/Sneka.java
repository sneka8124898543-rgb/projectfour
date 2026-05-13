package project3example;

import java.util.Scanner;

public class Sneka {

	
	public static void main(String[] args) {
		
		System.out.println("welcome");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Eid");
		int eid=sc.nextInt();
		System.out.println("Enter Ename");
		String ename=sc.next();
		System.out.println("Enter Esal");
		double esal=sc.nextDouble();
		
		System.out.println("Eid ::"+eid);
		System.out.println("Ename::"+ename);
		System.out.println("Esal ::"+esal);
		

	}
	
	
}

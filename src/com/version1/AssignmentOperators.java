package com.version1;

import java.util.Scanner;

public class AssignmentOperators {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int a = sc.nextInt();
		
		a+=5;
		
		System.out.println("Assignment of Addition: "+a);
		
		a-=4;
		
		System.out.println("Assignment of Subraction: "+a);
		
		sc.close();

	}

}

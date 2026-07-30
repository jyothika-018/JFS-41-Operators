package com.version1;

import java.util.Scanner;

public class ArithmeticOperators {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int a = sc.nextInt();
		
		int b = sc.nextInt();
		
		//int c = a+b;
		
		System.out.println("Addition : "+(a+b));
		
		System.out.println("Subraction : "+(a-b));
		
		System.out.println("Multplication : "+(a*b));
		
		System.out.println("Divison : "+(a/b));
		
		System.out.println("Remainder : "+(a%b));
		
		sc.close();

	}

}

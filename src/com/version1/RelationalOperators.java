package com.version1;

import java.util.Scanner;

public class RelationalOperators {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int a = sc.nextInt();
		
		int b = sc.nextInt();
		
		System.out.println("Is a Greater than b : "+(a>b));
		
		System.out.println("Is a lesser than b : "+(a<b));
		
		System.out.println("Is a Greater than or equal to b : "+(a>=b));
		
		System.out.println("Is a lesser than or equal to b : "+(a<=b));
		
		System.out.println("Is a equals to b : "+(a==b));
		
		System.out.println("Is a not equal to b : "+(a!=b));
	}

}

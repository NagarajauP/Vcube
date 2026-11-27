package com.conditionalstatements;

public class SwapDemo1 {

	public static void main(String[] args) {
		int a = 45;
		int b = 35;
		  
		
		a= a^b;
		b= a^b;
		a= a^b;
		
		System.out.println(a);
        System.out.println(b);
	}

}

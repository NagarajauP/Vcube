package com.arrays;

public class TestArrDemo14 {

	public static void main(String[] args) {
		char[] alphabets = { 'A', 'B', 'D', 'F', 'H' };
		
		for (char ch = 'A'; ch <= 'H'; ch++) {
			boolean found = false;
			
			for (char elements : alphabets) {
				
				if (ch == elements) {
					found = true;
					break;
				}
			}
			if (!found) {
				System.out.println("Missing Element :" + ch);

			}
		}
	}
}

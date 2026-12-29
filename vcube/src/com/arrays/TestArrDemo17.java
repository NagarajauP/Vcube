package com.arrays;

public class TestArrDemo17 {

	public static void main(String[] args) {
		char element[] = { 'A', 'B', 'C', 'A', 'D','B','D' };
		for (int i = 0; i < element.length; i++) {
			for (int j = i + 1; j < element.length; j++) {
				if (element[i] == element[j]) {
					System.out.println("Duplicate Element : " + element[i]);
				}

			}
		}
	}

}

package com.arrays;

public class TestArrDemo18 {

	public static void main(String[] args) {
		int[] values = { 10, 20, 10, 30, 20, 40 };
		for (int i = 0; i < values.length; i++) {
			int count = 0;
			for (int j = 0; j < values.length; j++) {
				if (values[i] == values[j]) {
					count++;

				}
			}
			if (count == 1) {
				System.out.println("Unique  :" + values[i]);
			}
		}
	}

}

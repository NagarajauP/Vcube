package com.arrays;

public class TestArrDemo12 {
//	Finding the Positive and Negative numbers in the given array
	public static void main(String[] args) {
		int num[] = { -2, 22, 0, 44, - 11, -23, 0, -12, 11, 32 };
		int positive = 0;
		int negative = 0;
		int zero = 0;
		for (int element : num) {
			if (element > 0) {
				positive++;

			} else if (element < 0) {
				negative++;

			} else {
				zero++;

			}

		}
		System.out.println("The Positive values are :" + positive);
		System.out.println("The Negative values are :" + negative);
		System.out.println("The zeros values are :" + zero);

	}

}

package com.arrays;

public class TestArrDemo16 {

	public static void main(String[] args) {
		int num[] = { 10, 20, 30,20, 40, 30,50, 40};
		for (int i = 0; i < num.length; i++) {

			for (int j = i + 1; j < num.length; j++) {
				if (num[i] == num[j]) {
					System.out.println("Duplicate number : " + num[i]);
					break;

				}

			}

		}
	}

}

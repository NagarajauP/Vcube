package com.arrays;
// Finding the missing element

public class TestArrDemo13 {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 4, 5 };
		int n = 5;
		int expectedsum = n * (n + 1) / 2;
		int actualsum = 0;
		for (int num : arr) {
			actualsum += num;
		}
		int missing = expectedsum - actualsum;
		System.out.println("Missing Number :" + missing);
	}

}

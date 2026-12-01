package com.arrays;

public class TestArrDemo10 {

	public static void main(String[] args) {
		int[] arr = { 1, 9, 7, 2, 1, 0 };
		int i = 0;
		int max = Integer.MIN_VALUE;
		int buyday = 0;
		int selday = 0;
		for (i = 0; i < arr.length; i++) {
			for (int j = i; j < arr.length; j++) {
				if (max < arr[j] - arr[i]) {
					max = arr[j] - arr[i];
					buyday = i;
					selday = j;
				}

			}

		}
		System.out.println("Best day to buy " + buyday);
		System.out.println("Best to sell " + selday);
		System.out.println("The profit we get " + max);
	}

}

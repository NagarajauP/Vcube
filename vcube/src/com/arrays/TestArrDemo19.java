package com.arrays;

public class TestArrDemo19 {

	public static void main(String[] args) {
		int[] num = { 10, 20, 30, 40, 50 };
		int targetsum = 60;
		for (int i = 0; i < num.length; i++) {
			for (int j = i+1; j < num.length; j++) {
				if (num[i] + num[j] == targetsum) {
					System.out.println(num[i] + "+" + num[j] + "=" + targetsum);

				}
			}
		}
	}

}

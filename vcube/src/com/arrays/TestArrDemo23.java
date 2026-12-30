package com.arrays;

import java.util.Arrays;

public class TestArrDemo23 {

	public static void main(String[] args) {
		int num[] = { 20, 2, 3, 34 };
		int prefix[] = new int[num.length];

		prefix[0] = num[0];
		for (int i = 1; i < num.length; i++) {
			prefix[i] = prefix[i - 1] + num[i];

		}
		System.out.println(Arrays.toString(prefix));
	}

}

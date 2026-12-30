package com.arrays;

public class TestArrDemo20 {

	public static void main(String[] args) {
		int matrix[][] = { { 10, 20, 30 }, { 40, 50, 60 }, { 70, 80, 90 } };
		int max = 0;
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix.length; j++) {
				max = matrix[j][i];
			}
			System.out.println("Column "+ i + " Maximum = " + max);
		}

	}

}

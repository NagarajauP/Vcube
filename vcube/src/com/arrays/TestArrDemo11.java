package com.arrays;

public class TestArrDemo11 {
//	Find the two smallest numbers
	public static void main(String[] args) {
		int n[] = { 22, 312, 348, 35, 48, 223 };
		int smallestnumber = Integer.MAX_VALUE;
		int secondsmallestnumber = Integer.MAX_VALUE;

		for (int number : n) {
			if (number < smallestnumber) {
				secondsmallestnumber = smallestnumber;
				smallestnumber = number;

			} else if (number < secondsmallestnumber && number != smallestnumber) {
				secondsmallestnumber = number;

			}

		}
		System.out.println("The Smallest number :" + smallestnumber);
		System.out.println("The Second Smallest number :" + secondsmallestnumber);
	}

}

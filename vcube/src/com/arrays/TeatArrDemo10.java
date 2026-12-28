package com.arrays;

public class TeatArrDemo10 {
// find the second largest number?
	public static void main(String[] args) {
		System.out.println("Main Method Start"); 
		int num[] = { 12, 3, 1, 13, 17, 16, 19 };
		int largest = Integer.MIN_VALUE;
		int Secondlargest = Integer.MIN_VALUE;

		for (int numbers : num) {
			if (numbers > largest) {
				Secondlargest = largest;
				largest = numbers;

			} else if (numbers > Secondlargest && numbers != largest) {
				Secondlargest = numbers;

			}

		}
		System.out.println("Largest number :" + largest);
		System.out.println("Second Largest :" + Secondlargest);
		System.out.println("Main Method ended");
	}

}

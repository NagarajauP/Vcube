package com.opps.exception;

public class TestExceptionDemo2 {

	public static void main(String[] args) {
//		int arr[] = { 1, 3, 4, 5, 7 };
//		String name = null;
		String a = "Error";
		System.out.println("Main method Started");
		try {
//			System.out.println(arr[5]);
//			System.out.println(name.charAt(6));
			System.out.println(a.charAt(7));

		} catch (ArrayIndexOutOfBoundsException e) {
			System.err.println(e.getMessage());
		} catch (NullPointerException e) {
			System.err.println(e.getMessage());
		} catch (StringIndexOutOfBoundsException e) {
			System.err.println(e.getMessage());

		}

		System.out.println("Main method ended");

	}

}

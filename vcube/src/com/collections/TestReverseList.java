package com.collections;

import java.util.LinkedList;

public class TestReverseList {

	public static void main(String[] args) {
		int num = 12345;
		LinkedList<Integer> list = new LinkedList<>();
		while (num > 0) {
			int digit = num % 10;
			list.addFirst(digit);
			num = num / 10;
		}
		System.out.println("Orininal List " + list);

		LinkedList<Integer> reversed = new LinkedList<>();

		for (int i = list.size() - 1; i >= 0; i--) {
			reversed.add(list.get(i));
		}
		int reverseNum = 0;
		for (int digit : reversed) {
			reverseNum = reverseNum * 10 + digit;

		}
		System.out.println("Reverse List : " + reversed);
		System.out.println("Reversed Number : " + reverseNum);
	}

}

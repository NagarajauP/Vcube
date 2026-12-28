package com.collections;

import java.util.Enumeration;
import java.util.Vector;

public class TestVectorDemo1 {

	public static void main(String[] args) {
		Vector<Integer> v = new Vector<>();
		v.addElement(10);
		v.addElement(20);
		v.addElement(30);
		v.addElement(40);
		v.addElement(50);
		v.addElement(60);
		v.addElement(70);
		v.addElement(80);
		v.addElement(90);
		v.addElement(100);
		System.out.println(v);
		System.out.println(v.size());
		
		System.out.println("====================================");
		
		Enumeration<Integer> num = v.elements();
		while (num.hasMoreElements()) {
			System.out.println(num.nextElement());

		}
	}

}

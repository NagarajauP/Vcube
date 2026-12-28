package com.collections;

import java.util.Enumeration;
import java.util.Vector;

public class TestVectorDemo2 {

	public static void main(String[] args) {
		Vector<String> vec = new Vector<>();
		vec.addElement("Dhoni");
		vec.addElement("Kohli");
		vec.addElement("Rohit Sharma");
		vec.addElement("Hardik Pandya");
		vec.addElement("Surya Kumar Yadav");
		vec.addElement("Vaibhav vamshi");
		System.out.println(vec);
		System.out.println(vec.size());
		System.out.println("---------------------------------------");

		Enumeration<String> evec = vec.elements();
		while(evec.hasMoreElements()) {
			System.out.println(evec.nextElement());
		}
	}

}

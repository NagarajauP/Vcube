package com.MultiThreading;

public class ThreadigDemo1 extends Thread {

	String stname;
	int Attendance;

	@Override
	public void run() {
		System.out.println("Name :" + stname + " " + "Percentage : " + Attendance);
	}

	public static void main(String[] args) {
		ThreadigDemo1 th1 = new ThreadigDemo1("Pandith", 98);
		ThreadigDemo1 th2 = new ThreadigDemo1("Narang", 80);
		ThreadigDemo1 th3 = new ThreadigDemo1("Vardha", 100);
		th1.start();
		th2.start();
		th3.start();

	}

	 ThreadigDemo1(String stname, int Attendance) {
		this.stname = stname;
		this.Attendance = Attendance;

	}

}

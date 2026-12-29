package com.MultiThreading;

class Loading extends Thread {

	public void run() {
		for (int i = 0; i <= 5; i++) {
			System.out.println("Loading....");
			try {
				Thread.sleep(1000);

			} catch (InterruptedException e) {
				System.out.println(e);
			}

		}
	}

}

class PleaseWait extends Thread {
	public void run() {
		for (int i = 0; i <= 5; i++) {
			System.out.println("PleaseWait....");
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				System.out.println(e);

			}

		}
	}
}

public class ThreadingDemo2 {

	public static void main(String[] args) {
		Loading l = new Loading();
		PleaseWait pw = new PleaseWait();
		l.start();
		pw.start();
	}

}

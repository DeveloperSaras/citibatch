package com.sks;

import java.util.concurrent.atomic.AtomicBoolean;

public class MyCustomThread extends Thread {

	private final AtomicBoolean shouldRun = new AtomicBoolean(false);

	@Override
	public void run() {

		shouldRun.set(true);

		for (int i = 1; shouldRun.get(); i++) {
			System.out.println(i);
		}

		System.out.println("The thread is stopped");
	}

	public void stopMyThread() {
		shouldRun.set(false);
	}

}

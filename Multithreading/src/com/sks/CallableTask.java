package com.sks;

import java.util.concurrent.Callable;

public class CallableTask implements Callable<String> {
	
	private String text;

	@Override
	public String call() throws Exception {
		  int letterCount = text.length();
		  Thread.sleep(3000);
	      return "This text contains : " + letterCount;
		
	}

	public CallableTask(String text) {
		super();
		this.text = text;
	}

}

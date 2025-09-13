package com.sks;

public class Cricketer {
	
	private String name;
	private int noOfRuns;
	private int noOfWickets;
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getNoOfRuns() {
		return noOfRuns;
	}
	public void setNoOfRuns(int noOfRuns) {
		this.noOfRuns = noOfRuns;
	}
	public int getNoOfWickets() {
		return noOfWickets;
	}
	public void setNoOfWickets(int noOfWickets) {
		this.noOfWickets = noOfWickets;
	}
	@Override
	public String toString() {
		return "Cricketer [name=" + name + ", noOfRuns=" + noOfRuns + ", noOfWickets=" + noOfWickets + "]";
	}
	public Cricketer(String name, int noOfRuns, int noOfWickets) {
		super();
		this.name = name;
		this.noOfRuns = noOfRuns;
		this.noOfWickets = noOfWickets;
	}
	
	

}

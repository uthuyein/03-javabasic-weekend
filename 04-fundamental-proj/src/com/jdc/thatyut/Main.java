package com.jdc.thatyut;

public class Main {

	public static void main(String[] args) {
		ThatyutCalculator cal = new ThatyutCalculator();
		String res = cal.calculate(27, "THUR");
		System.out.println("You are in " + res + " planet");
	}
}

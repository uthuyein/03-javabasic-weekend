package com.jdc.thatyut;

public class ThatyutCalculator {

	private String[] array = {"SUN","MON","TUE","WED",
			"SAT","THUR","YAHU","FRI"};
	
	String calculate(int age,String day) {
		int index = checkIndex(day);
		int modulo = age % 8 ;
		int count = 0;
		
		for(int i = index ; i <= array.length ; i ++) {	
							
			if (count == modulo) {
				return array[i - 1];
			}
			if (i >= array.length) {
				i = 0;
			}
			count ++;
		
		}
		return "Something went wrong";
	}
	
	int checkIndex(String day) {		
		for(int i = 0 ; i < array.length ; i ++) {
			if(day.equalsIgnoreCase(array[i])) {
				return i;
			}
		}
		return 0;
		
	}
}

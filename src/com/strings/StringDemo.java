package com.strings;

public class StringDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="java";
		String s2="java";
		System.out.println(s1);
		s1.concat("developer");
		System.out.println(s1);
		System.out.println(s1==s2);
		s1=s1+"developer";
		s2=s2+"developer";
		System.out.println(s1==s2);
		String s3="java"+"developer";
		String s4="java"+"developer";
		System.out.println(s3==s4);

	}

}

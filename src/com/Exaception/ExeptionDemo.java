package com.Exaception;

public class ExeptionDemo {
static String s="java";
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=90,b=0;
		System.out.println("enter main method");
		try {
			int res=a/b;
			//String s="";
			System.out.println(res);
			System.out.println(s.length());
			
		}catch(ArithmeticException e)
		{
			e.printStackTrace();
			System.out.println("can not divide by zero");
		}
		System.out.println("program running continuosly");
		

	}

}

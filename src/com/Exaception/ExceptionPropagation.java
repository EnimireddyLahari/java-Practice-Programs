package com.Exaception;

public class ExceptionPropagation {
	public static void m1()
	{
		System.out.println("m1 method start");
		try {
			m2();
			
		}catch(Exception e)
		{
			System.out.println("exception handled by m1");
		}
		
		System.out.println("m1 finished");
	}

	public static void m2()
	{
		System.out.println("m2 method start");
		m3();
		System.out.println("m2 finshed");
	}
	public static void m3()
	{
		System.out.println("m3 method start");
		int res=90/0;
		System.out.println("m3 finished");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		m1();
		System.out.println("program finished");

	}

}

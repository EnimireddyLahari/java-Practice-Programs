package com.Exaception;

public class ExceptionDemo {
    static String s;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10,b=0;
		try {
			System.out.println("it is outer try");
			int res=a/b;
			System.out.println(s.length());
		}
		catch(ArithmeticException  | NullPointerException e)
		{
			System.out.println("child ");
		}
		catch(Exception e1)
		{
			System.out.println("parent");
			e1.printStackTrace();//it prints the fully qualified erroe name
		}

	}

}

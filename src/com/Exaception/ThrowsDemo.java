package com.Exaception;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class ThrowsDemo {
	static void demo() throws FileNotFoundException
	{
		System.out.println("enter into demo method");
		int res=10/0;
		FileReader file=new FileReader("abc.txt");
		System.out.println("finish demo method");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			demo();
		}catch(Exception e)
		{
			System.out.println("exception handled");
		}
		System.out.println("finish main method");

	}

}

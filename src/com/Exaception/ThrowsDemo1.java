package com.Exaception;

public class ThrowsDemo1 {
	static void demo() throws Exception
	{
		int bal=1000,amt=2000;
		if(amt>bal)
		{
			throw new Exception("insufficient balance");
			//throw new RuntimeException("insufficient balance");
			
		}
		bal=bal-amt;
		System.out.println("success"+bal);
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

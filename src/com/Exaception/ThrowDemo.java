package com.Exaception;

import java.util.Scanner;

public class ThrowDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int bal=1000;
		System.out.println("enter withdraw amount");
		int amt=sc.nextInt();
		try {
			if(amt>bal)
			{
				throw new Exception("insuffiecient balance");
				
			}
			bal=bal-amt;
			System.out.println("withdraw success");
			System.out.println("remaining bal="+bal);
		}catch(Exception e)
		{
			System.out.println("withdraw failed");
			System.out.println(e.getMessage());
		}
		System.out.println("program finished");

	}

}

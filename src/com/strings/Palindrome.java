package com.strings;

public class Palindrome {
	public static void reverseString(String s)
	{
		String rev="";
		for(int i=0;i<s.length();i++)
		{
			rev=s.charAt(i)+rev;
		}
		System.out.println(rev);
		if(s==rev)
		{
			System.out.println("palindrome");
		}
		else
		{
			System.out.println("not a palindrome");
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Palindrome res=new Palindrome();
		res.reverseString("java");
		

	}

}

package com.strings;

public class ReverseString {
	public static void reverseString(String s)
	{
		String rev="";
		for(int i=s.length()-1;i>=0;i--)
		{
			rev=rev+s.charAt(i);
		}
		System.out.println(rev);
		//second way
		for(int i=0;i<s.length();i++)
		{
			rev=s.charAt(i)+rev;
		}
		System.out.println(rev);
		//using String buffer
		StringBuffer sb=new StringBuffer(s);
		System.out.println(sb.reverse());
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ReverseString res=new ReverseString();
		res.reverseString("java");

	}

}

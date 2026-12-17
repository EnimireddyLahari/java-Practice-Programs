package com.strings;

public class NumofOccur {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="javaEEdeve";
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)=='e' || s.charAt(i)=='E')
			{
				count++;
			}
		
		}
		System.out.println(count);

	}

}

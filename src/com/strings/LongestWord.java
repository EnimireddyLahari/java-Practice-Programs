package com.strings;

import java.util.Arrays;

public class LongestWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s= "I am a java developer";
		String str[]=s.split(" ");
		System.out.println(Arrays.toString(str));
		String longest="";
		for(int i=0;i<str.length;i++)
		{
			int st=str[i].length();
			if(st >longest.length())
			{
				longest=str[i];
				
			}
			
		}
		System.out.println(longest);

	}

}

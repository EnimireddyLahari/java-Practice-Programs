package com.strings;

import java.util.Arrays;

public class SubStringFreq {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1 = "we work to live and live to be happy live";
		String[] s=str1.split(" ");
		System.out.println(Arrays.toString(s));
		
		String word1="live";
		int count=0;
		for(int i=0;i<s.length;i++)
		{
			if(s[i].equals(word1))
			{
				count++;
			}
				
		}
		System.out.println(count);

	}

}

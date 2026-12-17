package com.strings;

public class Uniquchar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub4
		String s="javajavajavadevdevdev";
		String word=" ";
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			if(word.indexOf(ch)==-1)
			{
				word=word+ch;
			}
			
			
		}
		System.out.println(word);
		

	}

}

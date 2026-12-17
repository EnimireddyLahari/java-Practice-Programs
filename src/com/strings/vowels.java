package com.strings;

public class vowels {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="javadev";
		int count=0;
		char c[]=s.toCharArray();
		for(char arr:c)
		{
			if(arr =='a'||arr=='e'||arr == 'i'||arr=='o'||arr=='u')
			{
				System.out.println(arr);
				count++;
			}
		}
		System.out.println(count);

	}

}

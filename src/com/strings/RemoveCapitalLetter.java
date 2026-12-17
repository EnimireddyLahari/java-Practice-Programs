package com.strings;

public class RemoveCapitalLetter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s= "jAvA DeVeloPer";
		String str="ja123vaDEveloper";
		System.out.println(s.replaceAll("[A-Z]",""));
		System.out.println(s.replaceAll("[a-z]",""));
		System.out.println(str.replaceAll("[0-9]",""));
		String s2= "ja123vaDEveloper";

		
		System.out.println(s2.replaceAll("[aeiouAEIOU]",""));

	}

}

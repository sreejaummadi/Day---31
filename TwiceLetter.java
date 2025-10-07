package com.codegnan.Strings;

import java.util.Scanner;

public class TwiceLetter {
	public static String doubleCharacters(String str) {
		StringBuilder doubled=new StringBuilder();
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			doubled.append(ch).append(ch);
		}
		return doubled.toString();
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String : ");
		String Input=sc.nextLine();
		String doubledString=doubleCharacters(Input);
		System.out.println("Doubled Characters : "+doubledString);
	}

}

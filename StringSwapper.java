package com.codegnan.Strings;

import java.util.Scanner;

public class StringSwapper {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First String: ");
		String str1=sc.nextLine();
		System.out.println("Enter Second String : ");
		String str2=sc.nextLine();
		System.out.println("Before swapping : Str1= "+str1+ " and str2 is "+str2);
		str1=str1+str2;
		//extract the original str1 by taking substring from 0 to str1 length
		str2=str1.substring(0,str1.length()-str2.length());
		//extract the original str2 by taking substring from length of st
		str1=str1.substring(str2.length());
		System.out.println("After Swapping : str1= "+str1+" str2 "+str2);
	}

}

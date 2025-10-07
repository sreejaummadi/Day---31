package com.codegnan.Strings;

public class DuplicateCharacterCount {
	public static int countDuplicates(String str) {
		int count=0;
		for(int i=0;i<str.length();i++) {
			for(int j=i+1;j<str.length();j++) {
				if(str.charAt(i)==str.charAt(j)) {
					count++;
					break;
				}
			}
		}
		return count;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Helloooorrrcsgh";
		int duplicateCount=countDuplicates(str);
		System.out.println("Number of Duplicates: "+duplicateCount);
	}

}

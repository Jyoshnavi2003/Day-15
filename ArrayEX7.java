package com.codegnan.arrays;

import java.util.Scanner;

public class ArrayEX7 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++)
			arr[i]=sc.nextInt();
		boolean ans=false;
		if(arr[0]==arr[n-1])
			ans=true;
  System.out.println(ans);
	}

}

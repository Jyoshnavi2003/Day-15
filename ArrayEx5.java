package com.codegnan.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayEx5 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++)
			arr[i]=sc.nextInt();
		int max=arr[0]>arr[n-1]?arr[0]:arr[n-1];
		for(int i=0;i<n;i++)
		{
			arr[i]=max;
		}
		System.out.println(Arrays.toString(arr));
	}

}

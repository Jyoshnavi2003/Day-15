package com.codegnan.arrays;

import java.util.Arrays;

public class ArrayEx6 {

	public static void main(String[] args) {
		int arr[]= {8,0,9,4,55,0,0,8,7,0,3,4,0,8,0,45};
		int n=arr.length;
		int j=-1;
		for(int i=0;i<n;i++)
		{
			if(arr[i]==0)
			{
				j=i;
				break;
			}
		}
		for(int i=j+1;i<n;i++)
		{
			if(arr[i]!=0)
			{
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				j++;
			}
		}
		System.out.println(Arrays.toString(arr));

	}

}

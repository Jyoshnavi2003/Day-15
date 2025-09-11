package com.codegnan.arrays;

import java.util.Scanner;

public class ArrayEx2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of array : ");
        int n=sc.nextInt();
        int[] a=new int[n];
        System.out.print("enetr the values : ");
        for(int i=0;i<n;i++) {
        	a[i]=sc.nextInt();
        }
        if(a[0]==6 || a[n-1]==6) {
        	System.out.println("true");
        }else {
        	System.out.println("false");
        }
	}

}

package com.codegnan.arrays;

import java.util.Scanner;

public class ArrayEx3 {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc=new Scanner(System.in);
       // System.out.print("Enter the size of array : ");
        int n=sc.nextInt();
        int m=sc.nextInt();
        int[] a=new int[n];
        int[] arr=new int[m];
       // System.out.print("enetr the values : ");
        for(int i=0;i<n;i++) {
        	a[i]=sc.nextInt();
        }
        for(int j=0;j<m;j++) {
        	arr[j]=sc.nextInt();
        }
        
        if(n>0 && m>0) {
        if(a[0]==arr[0]|| a[n-1]==arr[m-1]) {
        	System.out.println("true");
        }else {
        	System.out.println("false");
        }
        }else {
        	System.out.println("0");
        }
	}

}
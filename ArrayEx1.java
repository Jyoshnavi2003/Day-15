package com.codegnan.arrays;

import java.util.Scanner;
public class ArrayEx1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter the array size : ");
    int n=sc.nextInt();
    int[] a=new int[n];
    System.out.print("Enter the values : ");
    for(int i=0;i<n;i++) {
    	a[i]=sc.nextInt();
    }
    int sum=0;
    	if(n==1) {
    		sum=a[0];
    	}
    if(n>1) {
    		sum=a[0]+a[1];
    	}
    System.out.println(sum);
}
}

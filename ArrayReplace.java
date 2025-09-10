package com.codegnan.arrays;
import java.util.*;
public class ArrayReplace {
public static int[] Method(int[] nums){
	if(nums[0]==2 && nums[1]==3) {
		nums[1]=0;
	}if(nums[1]==2 && nums[2]==3) {
		nums[2]=0;
	}
	return nums;
	
}
public static void printArray(int[] arr) {
	System.out.print("[");
	for(int i=0;i<arr.length;i++) {
		System.out.print(arr[i]);
		if(i<arr.length-1) {
			System.out.print(",");
		}
	}
	System.out.println("]");
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] testcases= {{1,2,3},{2,3,4},{1,2,2},{1,6,3},{3,1,2}};
       /*int[] arr1= {1,2,3};
       int[] arr2= {2,3,4};
       int[] arr3= {1,2,2};
       System.out.println(Arrays.toString(Method(arr1)));
       System.out.println(Arrays.toString(Method(arr2)));
       System.out.println(Arrays.toString(Method(arr3)));
       printArray(Method(arr1));*/
		for(int i=0;i<testcases.length;i++) {
			int[] result=Method(testcases[i]);
			System.out.print("testcases :" +(i+1) +" ");
			printArray(result);
			
		}
	}
    
}

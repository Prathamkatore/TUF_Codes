/*Given an integer array arr, find the contiguous subarray (containing at least one number) which
has the largest sum and returns its sum and prints the subarray.

Examples
Example 1:

Input: arr = [-2,1,-3,4,-1,2,1,-5,4] 

Output: 6 

Explanation: [4,-1,2,1] has the largest sum = 6. 

Examples 2: 

Input: arr = [1] 

Output: 1 

Explanation: Array has only one element and which is giving positive sum of 1. */
import java.util.*;
class ArrayAPP{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		int a[]=new int[6];
		System.out.println("Enter Array Elements :");
		for(int i=0;i<a.length;i++){
			a[i]=sc.nextInt();
			
		}
		
		Array as=new Array();
		
		System.out.println("Enter Target :");
		int target=sc.nextInt();
		
		int result = as.Sort_Array(a,target);
		
		System.out.println("max Subarray"+result);
		
	
	}
}
class Array{
	
	int Sort_Array(int a[],int target){
		int sum=0;
		int j=0;
		int max=0;
		for(int i=0;i<a.length;i++){
			
			sum+=a[i];
			while(sum>=target){
				int size=i-j+1;
				
				if(size>max){
					
					max=size;
				}
				sum-=a[j];
				j++;
			}
		}
		return max;
		
		
	
	}
	
}

/*Given an array nums of size n and an integer k, find the length of the longest sub-array that sums to k. If no such sub-array exists, return 0.


Examples:
Input: nums = [10, 5, 2, 7, 1, 9],  k=15

Output: 4

Explanation:

The longest sub-array with a sum equal to 15 is [5, 2, 7, 1], which has a length of 4. This sub-array starts at index 1 and ends at index 4, and the sum of its elements (5 + 2 + 7 + 1) equals 15. Therefore, the length of this sub-array is 4.

Input: nums = [-3, 2, 1], k=6

Output: 0

Explanation:

There is no sub-array in the array that sums to 6. Therefore, the output is 0.*/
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
		System.out.println("Enter k");
		int k=sc.nextInt();
		int ans=as.Longest(a,k);
		System.out.println("Longest subarray with size "+ans);
		
		
	}
}
class Array{
	
	int Longest(int a[],int k){
		int sum=0;
		int j=0;
		int max=0;
		for(int i=0;i<a.length;i++){// 1 2 3 4 5 6 
			
			sum+=a[i];
			
			if(sum==k){
				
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

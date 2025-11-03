/*Given an integer array nums, find the subarray with the largest sum and return the sum of the elements present in that subarray.



A subarray is a contiguous non-empty sequence of elements within an array.


Examples:
Input: nums = [2, 3, 5, -2, 7, -4]

Output: 15

Explanation:

The subarray from index 0 to index 4 has the largest sum = 15

Input: nums = [-2, -3, -7, -2, -10, -4]

Output: -2

Explanation:

The element on index 0 or index 3 make up the largest sum when taken as a subarray*/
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
		
		int result = as.Sort_Array(a);
		
		System.out.println("Max Sum of Subarray"+result);
		
	
	}
}
class Array{
	
	int Sort_Array(int a[]){
		int sum=a[0];
		int max=a[0];

		for(int i=1;i<a.length;i++){//[2, 3, 5, -2, 7, -4]14
			
			
			if(sum+a[i]<a[i]){
				
				sum=a[i];
				
			}
			else{
				sum+=a[i];
			}
			
			
			if( sum>max){
				
				max=sum;
				
			}
				
		}
		return max;
	
	}
	
}

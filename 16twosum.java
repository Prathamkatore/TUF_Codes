/*Given an array of integers nums and an integer target. Return the indices(0 - indexed) of two elements in nums such that they add up to target.



Each input will have exactly one solution, and the same element cannot be used twice. Return the answer in increasing order.


Examples:
Input: nums = [1, 6, 2, 10, 3], target = 7

Output: [0, 1]

Explanation:

nums[0] + nums[1] = 1 + 6 = 7

Input: nums = [1, 3, 5, -7, 6, -3], target = 0

Output: [1, 5]

Explanation:

nums[1] + nums[5] = 3 + (-3) = 0
*/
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
		System.out.println("Enter Target");
		int target=sc.nextInt();
		
		
		int result[]=as.Two_Sum(a,target);
	     
		System.out.println("["+result[0]+","+result[1]+"]");
		

		
		
	}
}
class Array{
	
	int[] Two_Sum(int a[],int target){// 1 2 3 4 5 6
		int ans[]=new int[2];
		
		for(int i=0;i<a.length;i++){
			
			for(int j=i+1;j<a.length;j++){
				
				if(a[i]+a[j]==target ){
					
					ans[0]=i;
					ans[1]=j;
					
					//break;
					
				}
			}
		}
		return ans;
	
	}
	
}

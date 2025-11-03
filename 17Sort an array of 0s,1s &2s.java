/*Given an array consisting of only 0s, 1s, and 2s. Write a program to in-place sort the array without using inbuilt sort functions. ( Expected: Single pass-O(N) and constant space)

Examples
Input: nums = [2,0,2,1,1,0]
Output: [0,0,1,1,2,2]

Input: nums = [2,0,1]
Output: [0,1,2]

Input: nums = [0]
Output: [0]*/
import java.util.*;
class ArrayAPP{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		int a[]=new int[6];
		System.out.println("Enter Array Elements :");
		for(int i=0;i<a.length;i++){
			int value=sc.nextInt();
			if(value>=0 && value<=2){
				a[i]=value;
			}
			else{
				System.out.print("Yedi");
				i--;
			}
		}
		
		Array as=new Array();
		
		int result[] = as.Sort_Array(a);
		
		System.out.println("After sorting");
		
		for(int i=0;i<result.length;i++){
			
			System.out.print(result[i]+" ");
		}	
	}
}
class Array{
	
	int[] Sort_Array(int a[]){
		
		for(int i=0;i<a.length;i++){
			
			for(int j=0;j<a.length-1;j++){
				
				if(a[j+1]<a[j]){
					int tmp=a[j];
					a[j]=a[j+1];
					a[j+1]=tmp;
				}
				
			}
		}
		return a;
	
	}
	
}

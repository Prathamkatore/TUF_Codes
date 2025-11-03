/*Given an array of nums of n integers. Every integer in the array appears twice except one integer. Find the number that appeared once in the array.


Examples:
Input : nums = [1, 2, 2, 4, 3, 1, 4]

Output : 3

Explanation : The integer 3 has appeared only once.

Input : nums = [5]

Output : 5

Explanation : The integer 5 has appeared only once.*/
import java.util.*;
class APP{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		
		int a[]=new int[5];
		System.out.println("Enter Elements ");
		for(int i=0;i<a.length;i++){
			a[i]=sc.nextInt();
		}
		Array as=new Array();
		
		int ans=as.Single_Number(a);
		System.out.println("Single NUmber : "+ans);
		
		
	}
}
class Array{
	
	int Single_Number(int a[]){
		
		for(int i=0;i<a.length;i++){// 1 1 2 1 3 3
			int cnt=0;
			for(int j=0;j<a.length;j++){
				
				if(a[i]==a[j]){
					cnt++;
					
				}
			}
			if(cnt==1){
				return a[i];		
			}
		}
		return -1;
		
	}
}

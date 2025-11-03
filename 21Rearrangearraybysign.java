/*Given an integer array nums of even length consisting of an equal number of positive and negative integers.Return the answer array in such a way that the given conditions are met:



Every consecutive pair of integers have opposite signs.


For all integers with the same sign, the order in which they were present in nums is preserved.


The rearranged array begins with a positive integer.

Examples:
Input : nums = [2, 4, 5, -1, -3, -4]

Output : [2, -1, 4, -3, 5, -4]

Explanation:

The positive number 2, 4, 5 maintain their relative positions and -1, -3, -4 maintain their relative positions

Input : nums = [1, -1, -3, -4, 2, 3]

Output : [1, -1, 2, -3, 3, -4]

Explanation:

The positive number 1, 2, 3 maintain their relative positions and -1, -3, -4 maintain their relative positions*/
import java.util.*;
class ArrayAPP{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		System.out.println("Enter Array Elements");
		for(int i=0;i<a.length;i++){
			a[i]=sc.nextInt();
			
		}
		
		Array as=new Array();
		
		int ans[]= as.Rearrange(a);
		for(int i=0;i<a.length;i++){
			System.out.print(ans[i]+" ");
		}
		
	}
}
class Array{
	
	int[] Rearrange(int a[]){
		 
		 int neg[]=new int[a.length];
		 int pos[]=new int[a.length];
		 int n=0,p=0;
		int k=0,j=0;
		 for(int i=0;i<a.length;i++){
			 
			 if(a[i]>0){
				
				pos[j++]=a[i];
				p++;
			 }
			 else if(a[i]<0){
				 
				neg[k++]=a[i];
				n++;
			 }
		 }
		k=0;
		j=0;
		int i=0;
		while(i!=a.length){
			
			if(j<p){
				
			a[i]=pos[j++];
			i++;
			}
			if(k<n){
			a[i]=neg[k++];
			i++;
			}
		}
			
		
		return a;
				
	}
	
}

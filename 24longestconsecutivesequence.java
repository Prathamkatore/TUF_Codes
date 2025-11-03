/*You are given an array of ‘N’ integers. You need to find the length of the longest sequence which contains the consecutive elements.

Examples

Example 1:

Input: [100, 200, 1, 3, 2, 4]

Output: 4

Explanation: The longest consecutive subsequence is 1, 2, 3, and 4.

Input: [3, 8, 5, 7, 6]

Output: 4

Explanation: The longest consecutive subsequence is 5, 6, 7, and 8.*/
 import java.util.*;
class ArrayAPP{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		int a[]=new int[7];
		System.out.println("Enter Array Elements");
		for(int i=0;i<a.length;i++){
			a[i]=sc.nextInt();
			
		}
		
		Array as=new Array();
		System.out.println("-----------------------------------------------------");
		as.longest(a);
		
		
	}
}
class Array{
	
	void longest(int a[]){// 3i 8 5 6 7
		
		for(int i=0;i<a.length;i++){
			
			for(int j=0;j<a.length-1;j++){
				
				if(a[j+1]<a[j]){
					int tmp=a[j];
					a[j]=a[j+1];
					a[j+1]=tmp;
				}
			}
		}
		int cnt=1;
		int max=0;
		for(int i=0;i<a.length-1;i++){// 1 2 3 4 10 20
		
		  //if duplicate is found
			if(a[i]==a[i+1]){
				continue;
			}
			//if next consecutive element  is find then cnt++
			if((a[i+1]-a[i])==1){
				
				cnt++;
			}
			else {//else reset cnt to 1 and if cnt>max then max=cnt
				if(cnt>max){
	
					max=cnt;
				}
				cnt=1;
			}
				
		}
		System.out.println("max"+max);
		
				
		
	}
}
/*Given an integer array nums of size n, return the majority element of the array.
The majority element of an array is an element that appears more than n/2 times in the array. The array is guaranteed to have a majority element.*/
 import java.util.*;
class APP{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		
		int a[]=new int[8];
		System.out.println("Enter Elements ");
		for(int i=0;i<a.length;i++){
			a[i]=sc.nextInt();
		}
		Array as=new Array();
		
		int ans=as.Majority(a);
		System.out.println("Majority : "+ans);
		
		
	}
}
class Array{
	
	int Majority(int a[]){
		
		for(int i=0;i<a.length;i++){// 1 1 2 1 1 2 3 4
			int cnt=0;
			
			for(int j=0;j<a.length;j++){
				
				if(a[i]==a[j]){
					cnt++;
					
				}
			}
			if(cnt>a.length/2){
				
				return a[i];
			}
		}
		return -1;
	}
}

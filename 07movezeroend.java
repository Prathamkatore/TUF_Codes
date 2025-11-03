/* You are given an array of integers, your task is to move all the zeros in the array to the end of the array 
and move non-negative integers to the front by maintaining their order.*/
 import java.util.*;
class APP{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		int a[]=new int[7];
		System.out.println("Enter Elements ");
		for(int i=0;i<a.length;i++){
			a[i]=sc.nextInt();
		}
		
		array as=new array();
		int ans[]=as.Move_Zero(a);
		for(int i=0;i<a.length;i++){
			System.out.print(a[i]+" ");
		}
	}
}
		
	
class array{
	
	int[]  Move_Zero(int a[]){// 1 0 2 0 1 0
		int start=0;
		for(int i=0;i<a.length;i++){
			
			if(a[i]!=0){
				int tmp=a[start];
				a[start]=a[i];
				a[i]=tmp;
				start++;
			}
		}
			
		return a;
		
		
	}
}

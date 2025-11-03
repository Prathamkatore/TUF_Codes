//Given an array of integers nums, return the value of the largest element in the array
import java.util.*;
class Array{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		System.out.println("Enter Elements ");
		for(int i=0;i<a.length;i++){
			a[i]=sc.nextInt();
		}
		largest le=new largest();
		
		int max=le.LargestElements(a);
		System.out.println("largest Element :"+max);
		
	}
}
class largest{
	
	int LargestElements(int a[]){
		
		int max=a[0];
		for(int i=0;i<a.length;i++){
			
			if(a[i]>max){
				max=a[i];
			}
			
		}
		return max;
	}
}

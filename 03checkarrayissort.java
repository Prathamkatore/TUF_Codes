/*Given an array of size n, write a program to check if the given array is sorted in (ascending / Increasing /
 Non-decreasing) order or not. If the array is sorted then return True, Else return False.*/
import java.util.*;
class APP{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		System.out.println("Enter Elements ");
		for(int i=0;i<a.length;i++){
			a[i]=sc.nextInt();
		}
		Array sa=new Array();
		boolean ans=sa.Check_Array(a);
		if(ans){
			System.out.println("Array is Sorted");
		}
		else{
			System.out.println("Array is Not Sorted");
		}
		
	}
}
class Array{
	
	boolean Check_Array(int a[]){
		
		for(int i=0;i<a.length-1;i++){//1 2 3 4 5
			if(a[i+1]<a[i]){
				return false;
			}
		}
		return true;
	}
}

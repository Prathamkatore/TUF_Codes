/*Given an array, and an element num the task is to find if num is present in the given array or not.
 If present print the index of the element or print -1.*/
  import java.util.*;
class APP{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		int a[]=new int[7];
		System.out.println("Enter Elements ");
		for(int i=0;i<a.length;i++){
			a[i]=sc.nextInt();
		}
		System.out.println("Enter Target");
		int t=sc.nextInt();
		Array ac=new Array();
		
		int ans=ac.Check_num(a,t);
		System.out.println("Elements Found At : "+ans);
	}
}
class Array{
	
	int Check_num(int a[],int target){
		
		for(int i=0;i<a.length;i++){
			if(a[i]==target){
				return i;
			}
		}
		return -1;
		
		
	}
}

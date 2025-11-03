/*Given an array, print all the elements which are leaders. A Leader is an element that is greater than all of the elements on its right side in the array.

Examples

Example 1:
Input:
 arr = [4, 7, 1, 0]
Output:
 7 1 0
Explanation:
 Rightmost element is always a leader. 7 and 1 are greater than the elements in their right side.

Example 2:
Input:
 arr = [10, 22, 12, 3, 0, 6]
Output:
 22 12 6
Explanation:
 6 is a leader. In addition to that, 12 is greater than all the elements in its right side (3, 0, 6), also 22 is greater than 12, 3, 0, 6.*/
 
 import java.util.*;
class ArrayAPP{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		int a[]=new int[4];
		System.out.println("Enter Array Elements");
		for(int i=0;i<a.length;i++){
			a[i]=sc.nextInt();
			
		}
		
		Array as=new Array();
		System.out.println("-----------------------------------------------------");
		as.leaders(a);
		
		
	}
}
class Array{
	
	void leaders(int a[]){
		int leader[]=new int[a.length];
		int max=a[a.length-1];
		int j=0;
		
		
		for(int i=a.length-2;i>=0;i--){//4 7 1 0m
			
			if(a[i]>max){
				leader[j++]=max;
				max=a[i];
				
				
			}
		}
		leader[j]=max;
		
	   for(int i=j;i>=0;i--)
		   System.out.print(leader[i]);
	   
		
		
	}
}
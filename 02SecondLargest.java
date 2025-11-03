/*Given an array of integers nums, return the second-largest element in the array.
 If the second-largest element does not exist, return -1.*/
import java.util.*;
class Array{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		System.out.println("Enter Elements ");
		for(int i=0;i<a.length;i++){
			a[i]=sc.nextInt();
		}
		SecondLargest sl=new SecondLargest();
		int smax=sl.largest(a);
		System.out.println("Second Largest "+smax);
		
		
	}
}
class SecondLargest{
	
	int largest(int a[]){
		
		int max=a[0];
		int smax=0;
		for(int i=1;i<a.length;i++){
			if(a[i]>max){
				smax=max;
				max=a[i];
			}
			else if(a[i]>smax){
				smax=a[i];
			}
		}
		return smax;
	}
}

				
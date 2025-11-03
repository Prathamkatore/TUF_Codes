/*Given an integer array sorted in non-decreasing order, remove the duplicates in place such that each unique
 element appears only once. The relative order of the elements should be kept the same.
If there are k elements after removing the duplicates, then the first k elements of the array should hold the
 final result. It does not matter what you leave beyond the first k elements.*/
 import java.util.*;
class APP{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		int a[]=new int[6];
		System.out.println("Enter Elements ");
		for(int i=0;i<a.length;i++){
			a[i]=sc.nextInt();
		}
		array as=new array();
		as.Remove_Duplicate(a);
		
	}
}
class array{
	
	void Remove_Duplicate(int a[]){// 1 2 2 3 3 4
		
		int left=0;
		int size=0;
		for(int right=1;right<a.length;right++){
			
			if(a[left]!=a[right]){
				left++;
				a[left]=a[right];
				size++;
			}
		}
		for(int i=0;i<=size;i++){
			System.out.print(a[i]+" ");
		}
	}
}

			
			
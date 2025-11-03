/*Given an array of N integers, left rotate the array by one place.*/
 import java.util.*;
class APP{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		int a[]=new int[4];
		System.out.println("Enter Elements ");
		for(int i=0;i<a.length;i++){
			a[i]=sc.nextInt();
		}
		array as=new array();
		as.Rotate(a);
		
		
	}
}
class array{
	
	void Rotate(int a[]){// 1i 2 3 4 5j
		
			
			int tmp=a[0];
			
			for(int i=0;i<a.length-1;i++){
				
				a[i]=a[i+1];
			}	
			a[a.length-1]=tmp;
			
		
		for(int i=0;i<a.length;i++){
			System.out.print(a[i]+" ");
		}
		
		
	}
}

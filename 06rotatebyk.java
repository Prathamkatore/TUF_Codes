/*Given an array of integers, rotating array of elements by k elements either left or right.*/
 import java.util.*;
class APP{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		System.out.println("Enter Elements ");
		for(int i=0;i<a.length;i++){
			a[i]=sc.nextInt();
		}
		System.out.println("enter k");
		int k=sc.nextInt();
		array as=new array();
		as.Rotate(a,k);
		
		
	}
}
class array{
	
	void Rotate(int a[],int k){// 1i 2i 3 4j 5
		int i=0;
		while(i!=k){
			int tmp=a[0];
			for(int j=0;j<a.length-1;j++){
				a[j]=a[j+1];
			}
			a[a.length-1]=tmp;
			i++;
		}
			
		for( i=0;i<a.length;i++){
			System.out.print(a[i]+" ");
		}
		
		
	}
}

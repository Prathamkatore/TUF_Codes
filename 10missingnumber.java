/*Given an integer array of size n containing distinct values in the range from 0 to n (inclusive), return the only number missing from the array within this range.*/
  import java.util.*;
class APP{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		
		int a[]=new int[5];
		System.out.println("Enter Elements ");
		for(int i=0;i<a.length;i++){
			a[i]=sc.nextInt();
		}
		Array as=new Array();
		System.out.println("Enter n ");
		int n=sc.nextInt();
		as.Missing_Number(a,n);
		
		
	}
}
class Array{
	
	void Missing_Number(int a[],int n){
		
		for(int i=0;i<a.length;i++){
			for(int j=0;j<a.length-1;j++){ //3 4 1 2 5
				
				if(a[j]>a[j+1]){
					int tmp=a[j];
					a[j]=a[j+1];
					a[j+1]=tmp;
				}
			}
			
		}
		
		int k=0;
		int i=0;
		while(k<=n){
			if( i<a.length && a[i]==k){
				i++;
			}
			else{
				System.out.print(k+" ");
			}
			k++;
		}
			
		
	}
}

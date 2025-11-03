/*Given two sorted arrays nums1 and nums2, return an array that contains the union of these two arrays.
 The elements in the union must be in ascending order.
The union of two arrays is an array where all values are distinct and are present in either the first array, 
the second array, or both.*/
  import java.util.*;
class APP{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		
		int a[]=new int[5];
		System.out.println("Enter Elements ");
		for(int i=0;i<a.length;i++){
			a[i]=sc.nextInt();
		}
		
		int b[]=new int[5];
		System.out.println("Enter Elements ");
		for(int i=0;i<b.length;i++){
			b[i]=sc.nextInt();
		}
		
		
		Array as=new Array();
		as.Union(a,b);
		
	}
}
class Array {
	
	void Union(int a[],int b[]){// 1 2i 2 4 5	1 3j 2 4 5 
		int c[]=new int[a.length+b.length];
		int k=0;
		int i=0;
		int j=0;
		while(i!=a.length && j!=b.length){	
			
			if(a[i]>b[j]){
				if(k==0||c[k-1]!=b[j])
					c[k++]=b[j];
					
			j++;
			}
			else if(b[j]>a[i]){
				if(k==0 || c[k-1]!=a[i])
				c[k++]=a[i];
				i++;
			}
			else{
				if(k==0 || c[k-1]!=a[i])
					c[k++]=a[i];
			i++;
			j++;
				
		}
		while(i<a.length){
            if (k==0 || c[k-1]!=a[i])
                c[k++]=a[i];
            i++;
        }

        
        while(j<b.length){
            if(k==0||c[k-1]!=b[j])
                c[k++]=b[j];
            j++;
        }
		
		int fa[]=new int [k];
		
		for( i=0;i<k;i++){
			fa[i]=c[i];
		}
		
		for( i=0;i<fa.length;i++){
			System.out.print(fa[i]+" ");
		}
		
		}
	}
}

		
		
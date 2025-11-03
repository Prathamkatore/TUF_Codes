import java.util.*;
class ArrayAPP{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		int a[]=new int[3];
		System.out.println("Enter Array Elements");
		for(int i=0;i<a.length;i++){
			a[i]=sc.nextInt();
			
		}
		
		Array as=new Array();
		System.out.println("-----------------------------------------------------");
		int ans[]= as.permutation(a);
		for(int i=0;i<a.length;i++){
			System.out.print(ans[i]+" ");
		}
		
	}
}
class Array{
	
	int[] permutation(int a[]){
		//find bp
		 int bp=-1; 
		 int ibp=0;
		for(int i=a.length-1;i>0;i--){// [1, 2, 3, 5, 6  4			
			if(a[i-1]<a[i]){
				bp=a[i-1];
				ibp=i-1;
				break;
			}
		}
		//bp==-1 reverse whole array and return
		if(bp==-1){
			int i=a.length-1;
			int k=0;
			while(k<=i){
				int tmp=a[k];//6
				a[k]=a[i];//
				a[i]=tmp;
				k++;
				i--;
			}
			return a;
		}
			
		
		//swap if bp!=-1 with element greater than bp
		for(int i=a.length-1;i>=0;i--){// 1 2 3bp 6 5 4
			
			if(a[i]>bp){
				int tmp=a[i];//4
				a[i]=bp;//
				a[ibp]=tmp;
				break;
			}
		}
		
		//reverse from ibp+1 upto end
		int i=a.length-1;
		int j=ibp+1;
		
			while(j<i){
				int tmp=a[j];
				a[j]=a[i];
				a[i]=tmp;
				j++;
				i--;
			}
		
		return a;
				
	}
	
}
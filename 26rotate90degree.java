/*✅ Step 1: Transpose the matrix

Swap mat[i][j] and mat[j][i].

After transpose:

1 4 7
2 5 8
3 6 9


Now rows became columns.

✅ Step 2: Reverse each row

Reverse elements in each row to get the clockwise rotation.

After reversing rows:

7 4 1
8 5 2
9 6 3


✅ That’s your rotated matrix!*/
import java.util.*;
class ArrayAPP{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		int a[][]=new int[3][3];
		System.out.println("Enter Array Elements");
		for(int i=0;i<a.length;i++){
			for(int j=0;j<a.length;j++){
				a[i][j]=sc.nextInt();
			}
		}
		
		Array as=new Array();
		System.out.println("-----------------------------------------------------");
		int ans[][]=as.matrix(a);
		for(int i=0;i<a.length;i++){
			for(int j=0;j<a.length;j++){
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
		
		
	}
}
class Array{
	
	int[][] matrix(int a[][]){// 3i 8 5 6 7
		
		for(int i=0;i<a.length;i++){
			
			for(int j=i;j<a.length;j++){
				
				int tmp=a[i][j];
				a[i][j]=a[j][i];
				a[j][i]=tmp;                
				   
				
			}
		}
	
		for(int i=0;i<a.length;i++){
			int start=0;
			int end=a.length-1;
			while(start<end){
				int tmp=a[i][start];
				a[i][start]=a[i][end];
				a[i][end]=tmp;
				start++;
				end--;
			}
				
		}
		return a;
					
		
				
		
	}
}
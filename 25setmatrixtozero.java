/*Given a matrix if an element in the matrix is 0 then you will have to set its entire column and row to 0 and then return the matrix.

Examples
Examples 1:

Input: matrix=[[1,1,1],[1,0,1],[1,1,1]]

Output: [[1,0,1],[0,0,0],[1,0,1]]

Explanation: Since matrix[2][2]=0.Therfore the 2nd column and 2nd row wil be set to 0.
 
Input: matrix=[[0,1,2,0],[3,4,5,2],[1,3,1,5]]

Output:[[0,0,0,0],[0,4,5,0],[0,3,1,0]]

Explanation:Since matrix[0][0]=0 and matrix[0][3]=0. Therefore 1st row, 1st column and 4th column will be set to 0*/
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
			
			for(int j=0;j<a.length;j++){
				
				
				if(a[i][j]==0){//	i=1 j=1
				    for(int k=0;k<a[i].length;k++){
						a[i][k]=0;
					}
				    for(int l=0;l<a.length;l++){	
                        a[l][j]=0;
                    }						
				    return a;	
				}
			}
		}
		return a;
					
		
				
		
	}
}
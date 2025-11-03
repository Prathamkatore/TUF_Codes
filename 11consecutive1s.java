/*(Given a binary array nums, return the maximum number of ā 1s in the array.
A binary array is an array that contains only 0s and 1s.
Input: nums = [1, 1, 0, 0, 1, 1, 1, 0]

Output: 3

Explanation:

The maximum consecutive 1s are present from index 4 to index 6, amounting to 3 1s

Input: nums = [0, 0, 0, 0, 0, 0, 0, 0]

Output: 0

Explanation:

No 1s are present in nums, thus we return 0*/
  import java.util.*;
class APP{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		int a[]=new int[10];
		System.out.println("Enter Elements ");
		for(int i=0;i<a.length;i++){
			int value=sc.nextInt();
			if(value !=0 && value!=1){
				System.out.print("WRONG ");
				i--;
			}
			else{
			a[i]=value;
			}
		}
		Array as=new Array();
		int ans=as.consecutive(a);
		System.out.println("consecutive 1s is :"+ans);
		
		
		
	}
}
class Array{
	
	int consecutive(int a[]){// 1 1 0 0 1 1 1
		int cnt=0;
		int max=0;
		for(int i=0;i<a.length;i++){
			
			if(a[i]==1 ){
				cnt++;
				if(cnt>max){
					max=cnt;
				}
				
			}else{
				cnt=0;
			}
		}
			return max;
	}
}

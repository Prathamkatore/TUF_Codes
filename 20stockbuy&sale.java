/*Given an array arr of n integers, where arr[i] represents price of the stock on the ith day. Determine the maximum profit achievable by buying and selling the stock at most once. 



The stock should be purchased before selling it, and both actions cannot occur on the same day.


Examples:
Input: arr = [10, 7, 5, 8, 11, 9]

Output: 6

Explanation: Buy on day 3 (price = 5) and sell on day 5 (price = 11), profit = 11 - 5 = 6.

Input: arr = [5, 4, 3, 2, 1]

Output: 0

Explanation: In this case, no transactions are made. Therefore, the maximum profit remains 0.*/
import java.util.*;
class ArrayAPP{
	public static void main(String x[]){
		Scanner sc=new Scanner(System.in);
		int a[]=new int[6];
		System.out.println("Enter Stock Price for "+a.length+" days");
		for(int i=0;i<a.length;i++){
			a[i]=sc.nextInt();
			
		}
		
		Array as=new Array();
		
		 as.Stock(a);
		
	}
}
class Array{
	
	void Stock(int a[]){//[10, 7, 5, 8, 11, 9]
		 int minPrice = a[0];
        int maxProfit = 0;
        int buy= a[0];
        int sell = a[0];
		for(int i=1;i<a.length;i++){//10p 7i 5 8 11 9
			
			if(a[i]<minPrice){
				minPrice=a[i];
			}
			int profit=a[i]-minPrice;
			
			if(profit>maxProfit){
				maxProfit=profit;
				buy=minPrice;
				sell=a[i];
			}
		}
		
		 System.out.println("Buy at price " + buyPrice + " and sell at price " + sellPrice +" profit = " + maxProfit);
			
	}
	
}

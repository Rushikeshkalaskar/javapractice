import java.util.*;
class revesion{
	public static void main(String []args){
		int []arr={4,5,8,6,9,2,7};
		int min=Integer.MAX_VALUE;
		int smin=Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++){
			if(arr[i]<min){
				smin=min;
				min=arr[i];
				
			}
			else if(arr[i]>min && arr[i]<smin){
				
				
				smin=arr[i];
			}
			
		}
		System.out.println(" "+min+"\t"+smin);
	}
}
class ppalindrome{
	public static void main(String []args){
		int arr[]={2,6,3,5,8,9};
		int s=0;
		int l=arr.length-1;
		boolean flag =true;
		while(s<l){
			if(arr[s]!=arr[l]){
				flag=false;
			}
			s++;
			l--;
		}
		if(flag){
			System.out.println("palindrome ");
			
		}
		else {
			System.out.println("not palindrome ");
		}
	}
}
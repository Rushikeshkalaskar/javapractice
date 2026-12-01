class rotateArrayByOne{
	public static void main(String[]args){
		int arr[]={10,20,30,40,50};
		int l=0;
		int r=l+1;
		while(r!=(arr.length)){
			int temp=arr[l];
			arr[l]=arr[r];
			arr[r]=temp;
			l++;
			r++;
		}
		for(int i:arr){
			System.out.print(i+"\t");
		}
	}
}
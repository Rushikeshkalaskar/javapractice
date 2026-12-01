class sumDigit{
	public static void main(String []args){
		int sum=0;
		int digit=0;
		int num=1234;
		do{
			digit=num%10;
			sum=sum+digit;
			num=num/10;
			
		}while(num!=0);
		System.out.println(sum);
	}
}
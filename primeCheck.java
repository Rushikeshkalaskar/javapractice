class primeCheck{
	public static void main(String []args){
		int num=9;
		boolean flag=true;
		if(num<=1){
			flag=false;
		}
		for(int i=2;i<=num/2;i++){
			if(num%i==0){
			flag=false;
			break;}
		}
		if(flag)
		{
			System.out.println("prime");
		}
		else {
			System.out.println("not prime");
		}
	}
}
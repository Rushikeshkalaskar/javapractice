class revesion2{
	public static void main(String []args){
		String str="apllpa";
		int s=0;
		int l=str.length()-1;
		boolean flag=true;
		while(s<l){
			if(str.charAt(s)!=str.charAt(l)){
				flag=false;
				break;
				
			}
			s++;
			l--;
		}
		if(flag){
			System.out.println("palindrome");
		}
		else {
			System.out.println("not palindrome");
			
		}
	
	}
}
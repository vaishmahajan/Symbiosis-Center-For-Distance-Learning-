 public class amstrong{
	public static void main(String[]args)
		{
		int num= 370;
		int result=0,temp= num;
		  while(num>0)
			{
			int rem = num%10;
			result= (result)+rem*rem*rem;
			num= num/10;
			}
			System.out.println("result="+result);
			if(temp==result){
				System.out.println("it is armstrong number : "+temp);
			}
			else{
			System.out.println("it is not amrstong num : "+temp);
}
}
}

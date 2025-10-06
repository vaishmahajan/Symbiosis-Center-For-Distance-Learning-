public class while1 {
    public static void main(String[] args) {
        {
		int num= 86;
		int result=0;
		  while(num>0)
			{
			int rem = num%10;
			result= (result*10)+rem;
			num= num/10;
			}
			System.out.println("result = "+result);
}
}
    }
    


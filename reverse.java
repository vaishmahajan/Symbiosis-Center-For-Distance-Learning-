import java.util.Scanner;
public class reverse{
	public static void main(String[] args)
		{
		Scanner ac = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = ac.nextInt();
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
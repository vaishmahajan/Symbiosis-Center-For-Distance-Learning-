import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        Scanner ac = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = ac.nextInt();
        for(int i=1;i<a;i++){
        a=a*i;
        System.out.println(a);
    }
}
}

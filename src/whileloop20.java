import java.util.Scanner;

public class whileloop20 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        int sum=0;
        int temp=n;
        while(n>0)
        {
            int d=n%10;
            sum=sum+(d*d*d);
            n=n/10;
        }

            if(temp==sum)
            {
             System.out.println("abstron number");
            }
            else {
                System.out.println("not abstron number");
            }
        }
}

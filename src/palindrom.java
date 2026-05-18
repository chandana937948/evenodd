import javax.swing.*;
import java.util.Scanner;

public class palindrom {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();
        int rev=0;
        int temp=n;
        while (n!=0) {
            int m = n % 10;
            rev = rev * 10 + m;
            n = n / 10;
        }
        System.out.println("Reverse is"+rev);

    if (temp==rev)

    {
        System.out.println("palindrom");
    }

    else

    {
        System.out.println(" not palindrom");
    }


}
}

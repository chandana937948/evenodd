import java.util.Scanner;

public class nexted {
    public static void main(String[] args){
        Scanner nf=new Scanner(System.in);
        System.out.println("Enter the value of a,b,c:");
        int a=nf.nextInt();
        int b=nf.nextInt();
        int c=nf.nextInt();
        if(a>b)
        {
            if(a>c)
            {
                System.out.println(a+"is largest");
            }
            else
            {
                System.out.println(c+"is largest");
            }
        }
        else
        {
            if(b>c)
            {
                System.out.println(b+"is the largest");
            }
            else
            {
                System.out.println(c+"is the largest");

            }
        }

    }
}

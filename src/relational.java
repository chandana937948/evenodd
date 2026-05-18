import java.util.Scanner;

public class relational {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the a and b values");
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("greater"+(a>b));
        System.out.println("greaterthan"+(a>=b));
        System.out.println("less"+(a<b));
        System.out.println("lessthan"+(a<=b));
        System.out.println("equals"+(a==b));
        System.out.println("not equals"+(a!=b));
    }
}


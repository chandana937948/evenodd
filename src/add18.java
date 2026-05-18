import java.util.Scanner;

public class add18 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the values a and b");
        int a= sc.nextInt();
        int b=sc.nextInt();
        System.out.println("greater"+(a>b));
        System.out.println("lesser"+(a<b));
        System.out.println("equals"+(a=b));
        System.out.println("greaterthan"+(a<=b));
        System.out.println("lessthan"+(a>=b));





    }
}

import java.util.Scanner;

public class assignment {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the a and b values");
        int a= sc.nextInt();
        int b=sc.nextInt();
        System.out.println(a&b);
        System.out.println(a|b);
        System.out.println(a^b);
        System.out.println(a<<2);
        System.out.println(a>>1);
        System.out.println(~a);

    }
}


import java.util.Scanner;

public class logical  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the a  and b values");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(a > b && b == 0);
        System.out.println(a != b || b > 2);
        System.out.println(!(a > b && b == 0));


    }
}

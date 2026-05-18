import java.util.Scanner;

public class fab22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int n = sc.nextInt();
        int s=0;
        int t=1;
        int i=1;
        do {
            System.out.println(s+ " ");
            int z = s + t;
            s=t;
            t=z;

            i++;
        }
        while(i<=n);

        }
}

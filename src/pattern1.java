import java.util.Scanner;

public class pattern1 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER THR NUMBERS");
        int n= sc.nextInt();
        for(int i=1;i<=n;i++)
        {
            for(int k=1;k<i;k++)
            {
                System.out.print(" ");
            }
            for(int j=i;j<=n;j++) {
                System.out.print("*");
            }
                System.out.println();

        }
    }
}

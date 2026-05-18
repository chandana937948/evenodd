import java.util.Scanner;

public class jump22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int i = 1;
        while (i <= 10) {
            if(i==4)
                break;
            System.out.println(i);
            i++;
        }
    }
}

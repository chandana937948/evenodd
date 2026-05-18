import java.util.Scanner;

public class statement {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the age");
        int age = obj.nextInt();
        if (age >= 18) {
            System.out.println("Eligible for vote");
        } else {
            System.out.println("Better try next year");
        }
    }
}


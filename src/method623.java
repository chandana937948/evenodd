import javax.swing.*;
import java.util.Scanner;

class bank {
    int balance = 500;

    public void deposite(int amount) {
        balance = balance + amount;
        System.out.println(amount + "amount deposite");
        System.out.println("total balance is" + balance);
    }

    public void withdraw(int amount) {
        if (amount <= balance)
        {
            balance = balance - amount;
            System.out.println(amount + "amount withdraw");
            System.out.println("total balance is" + balance);
        }
        else
        {
            System.out.println("insufficient amount");
        }

    }
}
public class method623 {
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            System.out.println("enter the amount for deposite");
             int a=sc.nextInt();
            bank obj=new bank();
            obj.deposite(a);
            Scanner sc1=new Scanner(System.in);
            System.out.println("enter the amount for withdraw");
            int b=sc1.nextInt();
            bank obj1=new bank();
            obj1.withdraw(b);
        }
}

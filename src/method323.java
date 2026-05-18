import java.util.Scanner;

class car
{
    int speed=100;
    public void carspeed(int b) {
        speed = speed + b;
        System.out.println("speed of car is"+speed+ " " + "km/h");
    }
}
public class method323 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("increase the accelator speed");
        int n=sc.nextInt();
        car obj=new car();
        obj.carspeed(n);
    }

}

class zomato extends Thread{
    public void run() {
        for (int i = 0; i < 5; i++) {


            System.out.println("order is conformed from zomato");
        }
    }
}
class swiggy extends Thread{
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("order conformed from swiggy");
        }
    }
}
public class multithread1 {
    public static void main(String[] args)
    {
        zomato obj1=new zomato();
        swiggy obj2=new swiggy();
        obj1.start();
        obj2.start();

    }

}

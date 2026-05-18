class zomatos implements Runnable{
    public void run() {
        for (int i = 0; i < 5; i++) {


            System.out.println("order is conformed from zomato");
        }
    }
}
class swiggys implements Runnable{
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("order conformed from swiggy");
        }
    }
}
public class multithread2 {
    public static void main(String[] args)
    {
        zomatos obj1=new zomatos();
        swiggys obj2=new swiggys();
        Thread t1=new Thread(obj1);
         Thread t2=new Thread(obj2);
        t1.start();
        try{
            Thread.sleep(2000);
        }catch(Exception e)
        {
          System.out.println(e);
    }
        t2.start();

    }
}

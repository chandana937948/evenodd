class user extends Thread
{
    String id;
    String name;
    String source;
    String destination;
    int price;
    int avcaptain;
    user(String id,String name,String source,String destination,int price,int avcaptain) {
        this.id = id;
        this.name = name;
        this.source = source;
        this.destination = destination;
        this.price = price;
        this.avcaptain = avcaptain;
    }
        public void run()
        {
            System.out.println("waiting for captain");
            try {
                Thread.sleep(5000);
            } catch (Exception e) {
                System.out.println(e);
            }
            if(avcaptain>0)
            {
                System.out.println("booked for"+name);
            }
            else
            {
                System.out.println("not available avcaptain");
            }
            System.out.println(id+" "+source+" "+destination+" "+price);
        }
    }
 class captain extends Thread
 {
     String id;
     String name;
     String app;
     captain(String id,String name,String app)
     {
         this.id=id;
         this.name=name;
         this.app=app;

     }
     public void run()
     {
         System.out.println("waiting for user");
         try {
             Thread.sleep(5000);
         } catch (Exception e) {
             System.out.println(e);
         }
         if(app=="rapido")
         {
             System.out.println("rapido is accept");
         }
         else {
             System.out.println("waiting for user");
         }
             System.out.println(id+" "+name);

         }
     }

 class cab extends Thread
 {
     String vehicle;
     int seats;
     String acornonac;
     int price;
     cab(String vehicle,int seats,String acornonac,int price)
     {
         this.vehicle=vehicle;
         this.seats=seats;
         this.acornonac=acornonac;
         this.price=price;
     }
     public void run()
     {
         System.out.println(vehicle+" "+seats+" "+acornonac+" "+price);
     }
 }
 public class multithread5 {
    public static void main(String[] args)
    {
        user obj=new user("cl5203561","chandu","bangl","hyb",200,5);
        obj.start();
        captain obj1=new captain("cl143","seenu","rapido");
        obj1.start();
        cab obj3=new cab("z123",5,"ac",5000);
        obj3.start();

    }
}

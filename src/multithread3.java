class zepto extends Thread {
    String id;
    String pname;
    int price;

    zepto(String id, String name, int price) {
        this.id = id;
        this.pname = pname;
        this.price = price;
    }

    public void run() {
        System.out.println("order is conform with id fromzepto");

        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("order is on the way from zepto");

        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("product details from zepto");

        System.out.println(pname + " " + price);
    }
}

class instamart extends Thread
{
    String id;
    String name;
    int quantity;
    instamart(String id,String name,int quantity)
    {
        this.id=id;
        this.name=name;
        this.quantity=quantity;
    }public void run() {
    System.out.println("order is conform with id from instamart");

    try {
        Thread.sleep(2000);
    } catch (Exception e) {
        System.out.println(e);
    }
    System.out.println("order is on the way from instamart");

    try {
        Thread.sleep(2000);
    } catch (Exception e) {
        System.out.println(e);
    }
    System.out.println("product details from instamart");

    System.out.println(name + " " + quantity);
}
}


class bigmarket extends Thread{
    String id;
    String colour;
    String kgs;
    bigmarket(String id,String colour,String kgs)
    {
        this.id=id;
        this.colour=colour;
        this.kgs=kgs;
    }
    public void run() {
        System.out.println("order is conform with id from bigmarket");

        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("order is on the way from bigmarket");

        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("product details from bigmarket");

        System.out.println(colour + " " + kgs);
    }
}

class game extends Thread
{
    String gname;
    String loadingtime;
    game(String name,String loadingtime)
    {
        this.gname=gname;
        this.loadingtime=loadingtime;
    }
        public void run() {
        System.out.println("show me the game name");
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e);
        }
                System.out.println("lets start the game");
                try {
                    Thread.sleep(2000);
                } catch (Exception e) {
                    System.out.println(e);
                }System.out.println("game is going on");
            try {
                Thread.sleep(2000);
            } catch (Exception e) {
                System.out.println(e);
            }
            System.out.println("game completed");

            System.out.println(loadingtime);


    }


}
 public class multithread3 {
    public static void main(String[] args)
    {
        zepto z=new zepto("c23z","apple",200);
        z.start();
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e);
        }
        instamart i=new instamart("v123","mango",2);
        i.start();
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e);
        }
        zepto z1=new zepto("s12345","chacolate",100);
        z1.start();
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e);
        }
        bigmarket b=new bigmarket("x1123","red","2");
        b.start();
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e);
        }
        game g=new game("kandycrush","5sec");
        g.start();

    }
}


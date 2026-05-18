abstract class Bank1
{
    String id;
     int amount;
    Bank1(String id,int amount)
    {
        this.id = id;
        this.amount = amount;
    }
        abstract void display();

}
class stores extends Bank1 {

    String sname;
    stores(String id, int amount, String sname) {
        super(id,amount);
        this.sname = sname;

    }

    public void display() {
        System.out.println(id+ " " +amount+ " " +sname);
    }
}

    class refund extends Bank1
    {
        String reason;
        refund(String id,int amount,String reason)
        {
            super(id,amount);
            this.reason=reason;
        }
        public void display()
        {
            System.out.println(id+" "+amount+" "+reason);
        }
    }


public class abstract329 {
   public static void main(String[] args) {

        stores obj1=new stores("u123456",1000,"insta mart");
        obj1.display();
        refund obj2=new refund("500",9876,"Wrong product");
        obj2.display();

    }
}

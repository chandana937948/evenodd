interface ffruits
{
    void apple(String colour,int price);
    void mango(String name,int price);
}
class sfruits implements ffruits{
    public void apple(String colour,int price)
    {
        System.out.println(colour+" "+price);
    }
    public void mango(String name,int price)
    {
        System.out.println(name+" "+price);
    }
}
public class interface730 {
    public static void main(String[] args)
    {
        sfruits obj=new sfruits();
        obj.apple("red",200);
        obj.mango("sweet mangoes",250);

    }
}

class product
{
    String colour;
    double price;
    product(String colour,double price)
    {
        this.colour=colour;
        this.price=price;
    }
    public void pdetails()
    {
        System.out.println(colour+" "+price*0.5);
    }
}
class electronics extends product
{
    electronics(String colour,double price)
    {
        super(colour,price);
    }
    public void eldeials()
    {
        System.out.println(colour+" "+price*0.3);
    }
}
class grocery extends product
{
    grocery(String colour,double price)
    {
        super(colour,price);
    }
    public void grodeials()
    {
        System.out.println(colour+" "+price*0.4);
    }
}
class fashion extends product
{
    fashion(String colour,double price)
    {
        super(colour,price);
    }
    public void fadetails()
    {
        System.out.println(colour+" "+price*0.2);
    }
}
public class hierarch327 {
    public static void main(String[] args){
        product obj=new product("white",9000000);
        obj.pdetails();
        electronics aa=new electronics("black",1000000);
        aa.eldeials();
        grocery obj1=new grocery("green",1000);
        obj1.grodeials();
        fashion obj2=new fashion("blue",2000);
        obj2.fadetails();
    }
}



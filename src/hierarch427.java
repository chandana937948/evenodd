class carss
{
    String colour;
    double price;
    carss(String colour,double price)
    {
        this.colour=colour;
        this.price=price;
    }
    public void cdetails()
    {
        System.out.println(colour+" "+price);
    }
}
class bmw extends carss
{
    bmw(String colour,double price)
    {
        super(colour,price);
    }
    public void bdeials()
    {
        System.out.println(colour+" "+price);
    }
}
class audi extends carss
{
    audi(String colour,double price)
    {
        super(colour,price);
    }
    public void adeials()
    {
        System.out.println(colour+" "+price);
    }
}
public class hierarch427 {
    public static void main(String[] args){
        bmw bb=new bmw("white",9000000);
        bb.bdeials();
        audi aa=new audi("black",1000000);
        aa.adeials();
    }
}


